class FileSystem {
    // Each node represents a file or directory in the tree
    class TrieNode {
        Map<String, TrieNode> children;
        String content;  // null for directories, non-null for files

        TrieNode() {
            children = new HashMap<>();
            content = null;
        }
    }

    TrieNode root;

    public FileSystem() {
        root = new TrieNode();
    }

    // Navigate from root to the node at the given path
    private TrieNode navigate(String path) {
        TrieNode node = root;
        if (path.equals("/")) return node;
        String[] parts = path.split("/");
        for (int i = 1; i < parts.length; i++) {
            node = node.children.get(parts[i]);
        }
        return node;
    }

    // Navigate and create missing nodes along the way
    private TrieNode navigateAndCreate(String path) {
        TrieNode node = root;
        if (path.equals("/")) return node;
        String[] parts = path.split("/");
        for (int i = 1; i < parts.length; i++) {
            node.children.putIfAbsent(parts[i], new TrieNode());
            node = node.children.get(parts[i]);
        }
        return node;
    }

    public List<String> ls(String path) {
        TrieNode node = navigate(path);
        // If it's a file, return just the file name
        if (node.content != null) {
            String[] parts = path.split("/");
            return Collections.singletonList(parts[parts.length - 1]);
        }
        // Otherwise return sorted children names
        List<String> result = new ArrayList<>(node.children.keySet());
        Collections.sort(result);
        return result;
    }

    public void mkdir(String path) {
        navigateAndCreate(path);
    }

    public void addContentToFile(String filePath, String content) {
        TrieNode node = navigateAndCreate(filePath);
        // Append content (initialize if first write)
        if (node.content == null) {
            node.content = content;
        } else {
            node.content += content;
        }
    }

    public String readContentFromFile(String filePath) {
        return navigate(filePath).content;
    }
}
