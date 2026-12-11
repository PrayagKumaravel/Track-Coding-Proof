class Pair{
    int id;
    int time;
    public Pair(int id,int time){
        this.id=id;
        this.time=time;
    }
}
//user -> followings 
//user -> his data
class Twitter {
    HashMap<Integer,List<Integer>> pr;
    HashMap<Integer,PriorityQueue<Pair>> data;
    int time=0;
    public Twitter() {
        pr=new HashMap<>();
        data=new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->Integer.compare(a.time,b.time));
        if(data.containsKey(userId)){
            pq=new PriorityQueue<>(data.get(userId));
        }
        if(pq.size()<10){
            pq.offer(new Pair(tweetId,time));
        }
        else{
            if(time>pq.peek().time){
                pq.poll();
                pq.offer(new Pair(tweetId,time));
            }
        }
        data.put(userId,pq);//after changig data , say user ifd -> new data
        time++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        //his and his followings
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->Integer.compare(a.time,b.time));
        List<Integer> ans=new ArrayList<>();
        if(data.containsKey(userId)){//if hisdata is present
            pq=new PriorityQueue<>(data.get(userId));
        }
        if(pr.containsKey(userId)){//if followeings rae there
            for(int x:pr.get(userId)){
                if(!data.containsKey(x)){
                    continue;
                }
                PriorityQueue<Pair> hq=new PriorityQueue<>(data.get(x));
                while(!hq.isEmpty()){
                    Pair curr=hq.poll();
                    if(pq.size()<10){
                        pq.offer(curr);
                    }
                    else if(curr.time>pq.peek().time){
                        pq.poll();
                        pq.offer(curr);
                    }
                }
            }
        }
        while(!pq.isEmpty()){
            ans.add(pq.poll().id);
        }
        Collections.reverse(ans);
        return ans;
    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId==followeeId){
            return;
        }
        List<Integer> followings=new ArrayList<>();
        if(pr.containsKey(followerId)){
            followings=pr.get(followerId);
        }
        if(!followings.contains(followeeId)){
            followings.add(followeeId);
        }
        pr.put(followerId,followings);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(!pr.containsKey(followerId)){
            return;
        }
        List<Integer> followings=pr.get(followerId);
        for(int i=0;i<followings.size();i++){
            if(followings.get(i)==followeeId){
                followings.set(i,followings.get(followings.size()-1));
                followings.remove(followings.size()-1);
                return;
            }
        }
        pr.put(followerId,followings);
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