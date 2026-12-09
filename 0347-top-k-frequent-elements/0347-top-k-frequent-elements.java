class Pair{
    int key;
    int value;
    public Pair(int key,int value){
        this.key=key;
        this.value=value;
    }
}
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<Pair> hr=new PriorityQueue<>((a,b)-> Integer.compare(a.value,b.value));
        HashMap<Integer,Integer> pr=new HashMap<>();
        for(int x:nums){
            if(pr.containsKey(x)){
                pr.put(x,pr.get(x)+1);
            }
            else{
                pr.put(x,1);
            }
        }
        for(int x:pr.keySet()){
            int value=pr.get(x);
            if(hr.size()<k){
                hr.offer(new Pair(x,value));
            }
            else{
                if(value>hr.peek().value){
                    hr.poll();
                    hr.offer(new Pair(x,value));
                }
            }
        }
        int[] ans=new int[k];
        int i=0;
        while(!hr.isEmpty()){
            ans[i]=hr.poll().key;
            i++;
        }
        return ans;
    }
}