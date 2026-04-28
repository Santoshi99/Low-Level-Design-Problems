class LRUCache {
    
    class Node{
        int key, value;
        Node prev, next;
        public Node(int key, int value){
            this.key = key;
            this.value = value;
        }
    }

    private int capacity;
    private Map<Integer, Node> cache;
    private Node head, tail; 

    public LRUCache(int capacity) {
         this.capacity = capacity;
         this.cache = new HashMap<>();
         head = new Node(0,0);
         tail = new Node(0,0);
         head.next = tail;
         tail.prev = head;
    }
    
    public int get(int key) {
         
         if(cache.containsKey(key)){
            Node node = cache.get(key);
            removeNode(node);
            addToFront(node);
            return node.value;
         }
         return -1;
    }
    
    public void put(int key, int value) {
          
          if(cache.containsKey(key)){
            Node node = cache.get(key);
            node.value = value;
            removeNode(node);
            addToFront(node);
          }
          else{
            Node node = new Node(key, value);
            cache.put(key,node);
            addToFront(node);
            if(cache.size()>capacity){
                Node lru = tail.prev;
                removeNode(lru);
                cache.remove(lru.key);
            }
          }
    } 

    private void removeNode(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    } 

    private void addToFront(Node node){
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
        
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
