class Pair{
    int value;
    int dis;
    public Pair(int value,int dis){
        this.value=value;
        this.dis=dis;
    }
}
class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        //max heap
        PriorityQueue<Pair> pr=new PriorityQueue<>((a,b)->Integer.compare(b.dis,a.dis));
        for(int y:arr){
            int dis=Math.abs(y-x);
            if(pr.size()<k){
                pr.offer(new Pair(y,dis));
            }
            else{
                if(dis<pr.peek().dis){ // checing incoing < max then poll out max , use max heap
                    pr.poll();
                    pr.offer(new Pair(y,dis));
                }
            }
        }
        //k smalleest 
        List<Integer> ans=new ArrayList<>();
        while(!pr.isEmpty()){
            ans.add(pr.poll().value);
        }
        Collections.sort(ans);
        return ans;
    }
}