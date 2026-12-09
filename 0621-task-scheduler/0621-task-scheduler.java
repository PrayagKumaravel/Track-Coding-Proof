class Pair{
    int value;
    int time;
    public Pair(int value,int time){
        this.value=value;
        this.time=time;
    }
}
class Solution {
    public int leastInterval(char[] tasks, int n) {
        //find the freq , mark all as available , use larger freq task, then using at ith time then i can use after i+nth tme..so make it  into cooling queue time colsing end time as i+n wheni come to i+nth time, i check for max freq availbilty and use it reduce freq. push it ot queue with end cooling time...then check cooling queue, if front end time is curr, then from next it has to be availabe so make front as available and move to enxt time..
        //at every poitn  i want the max freq, so max heap is best choice
        PriorityQueue<Integer> pr=new PriorityQueue<>(Collections.reverseOrder());
        Queue<Pair> q=new LinkedList<>();
        HashMap<Character,Integer> hr=new HashMap<>();
        for(char x:tasks){
            if(hr.containsKey(x)){
                hr.put(x,hr.get(x)+1);
            }
            else{
                hr.put(x,1);
            }
        }
        for(char ch:hr.keySet()){
            pr.offer(hr.get(ch));
        }
        int time=0;
        while(!pr.isEmpty() || !q.isEmpty()){
            time++;
            if(pr.size()!=0){
                int a=pr.poll()-1;
                if(a>0){
                    q.offer(new Pair(a,time+n));
                }
            }
            if(!q.isEmpty() && q.peek().time==time){
                //from next time it ahs to in availbale state so offer it to availabilty before going out
                pr.offer(q.poll().value);
            }
            
        }
        return time;
    }
}