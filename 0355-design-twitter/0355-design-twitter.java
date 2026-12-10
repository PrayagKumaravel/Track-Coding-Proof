class Pair{
    int id;
    int time;
    public Pair(int id,int time){
        this.id=id;
        this.time=time;
    }
}
class Twitter {
    HashMap<Integer,PriorityQueue<Pair>> data;
    HashMap<Integer,List<Integer>> pr; 
    int time=0;
    public Twitter() {
        data=new HashMap<>();
        pr=new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->Integer.compare(a.time,b.time));
        if(data.containsKey(userId)){
            pq=data.get(userId);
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
        data.put(userId,pq);
        time++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> ans=new ArrayList<>();
        PriorityQueue<Pair> pq=data.containsKey(userId)?new PriorityQueue<>(data.get(userId)):new PriorityQueue<>((a,b)->Integer.compare(a.time,b.time));
        if(pr.containsKey(userId)){
        for(Integer x:pr.get(userId)){

            //taken follwings-> if there data is not availble they wonbe in data hashm,ap..if not skip them
            if(!data.containsKey(x)){
                continue;
            }
            PriorityQueue<Pair> hq=new PriorityQueue<>(data.get(x));
            while(!hq.isEmpty()){
                if(pq.size()<10){
                    pq.offer(hq.poll());
                }
                else{
                    pq.offer(hq.poll());
                    pq.poll();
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
        List<Integer> list=new ArrayList<>();
        if(pr.containsKey(followerId)){
            list=pr.get(followerId);
        }
        if(list.contains(followeeId)){
            return;
        }
        list.add(followeeId);
        pr.put(followerId,list);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(followerId==followeeId){
            return;
        }
        if(!pr.containsKey(followerId)){
            return;
        }
        List<Integer> list=pr.get(followerId);
        for(int i=0;i<list.size();i++){
            if(list.get(i).equals(followeeId)){
                list.set(i,list.get(list.size()-1));
                list.remove(list.size()-1);
                return;
            }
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