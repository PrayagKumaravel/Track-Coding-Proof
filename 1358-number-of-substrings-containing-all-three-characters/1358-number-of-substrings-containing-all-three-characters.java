class Solution {
    public int numberOfSubstrings(String s) {
        int[] hash={-1,-1,-1};
        //track recent index always
        //count increases min(occurence index)+1
        int ans=0;
        int count=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(hash[ch-'a']==-1){
                count++;
            }
            hash[ch-'a']=right;
            if(count==3){
                ans+=Math.min(Math.min(hash[0],hash[1]),hash[2])+1;
            }
        }
        return ans;
    }
}