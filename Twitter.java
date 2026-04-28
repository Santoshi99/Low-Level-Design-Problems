class Twitter {
    
    Map<Integer, List<int[]>> tweets;
    Map<Integer, Set<Integer>> following;
    int timestamp;

    public Twitter() {
        tweets = new HashMap<>();
        following = new HashMap<>();
        timestamp = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
         tweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[]{timestamp++, tweetId});
    }
    
    public List<Integer> getNewsFeed(int userId) {
                // Max-heap: [timestamp, tweetId, userId, index in that user's tweet list]

         PriorityQueue<int[]> orderedTweets = new PriorityQueue<>((a,b)->b[0]-a[0]);

         addMostRecentTweets(orderedTweets, userId);
         for(int followeeId: following.getOrDefault(userId, new HashSet<>())){
            addMostRecentTweets(orderedTweets, followeeId);
         }
         
         List<Integer> feed  = new ArrayList<>();
         while(!orderedTweets.isEmpty() && feed.size() < 10){
               int[] top = orderedTweets.poll();
               feed.add(top[1]);

               int nextIndex = top[3]-1;
               if(nextIndex >= 0){
                  int user = top[2];
                  List<int[]> tweetsOfUser = tweets.get(user);
                  int[] nextTweet = tweetsOfUser.get(nextIndex);
                  orderedTweets.offer(new int[]{nextTweet[0], nextTweet[1], top[2], nextIndex});
               }
         }
         return feed;
    }

    private void addMostRecentTweets(PriorityQueue<int[]> orderedTweets, int userId){
        List<int[]> userTweets = tweets.get(userId);
        if(userTweets != null && !userTweets.isEmpty()){
            int lastIndex = userTweets.size()-1;
            int[] latest = userTweets.get(lastIndex);
            orderedTweets.offer(new int[]{latest[0], latest[1], userId, lastIndex});
        }
    }
    
    public void follow(int followerId, int followeeId) {
        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followingIds = following.get(followerId);
        if(followingIds != null){
            followingIds.remove(followeeId);
        }
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */
