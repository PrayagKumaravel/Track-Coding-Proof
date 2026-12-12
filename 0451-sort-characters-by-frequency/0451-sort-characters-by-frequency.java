class Pair{
    char ch;
    int freq;
    public Pair(char ch,int freq){
        this.ch=ch;
        this.freq=freq;
    }
}
class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> pr=new HashMap<>();
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->Integer.compare(b.freq,a.freq));
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(pr.containsKey(ch)){
                pr.put(ch,pr.get(ch)+1);
            }
            else{
                pr.put(ch,1);
            }
        }
        for(Character key:pr.keySet()){
            pq.offer(new Pair(key,pr.get(key)));
        }
        StringBuilder ans=new StringBuilder();
        while(!pq.isEmpty()){
            Pair curr=pq.poll();
            char ch=curr.ch;
            int freq=curr.freq;
            while(freq>0){
                ans.append(ch+"");
                freq--;
            }
        }
        return ans.toString();
    }
}