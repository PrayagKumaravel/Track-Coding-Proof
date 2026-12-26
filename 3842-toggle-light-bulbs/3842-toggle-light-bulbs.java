class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] hash=new int[101];
        for(int x:bulbs){
            hash[x]++;
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<hash.length;i++){
            if((hash[i]&1)==1){
                ans.add(i);
            }
        }
        return ans;
    }
}