class Solution {
    public int numberOfSubstrings(String s) {
        int ans=0;
        int[] hash={-1,-1,-1};
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            hash[ch-'a']=right;
            ans+=Math.min(Math.min(hash[0],hash[1]),hash[2])+1; // why till now i have seen til right..so if all a,b,c is found then possible substirng are 0 to right etc till min(a,b,c,) index to right..which is min(a,b,c,)+1 subarrays.....always update the index becuase the number of subarrays depends on it

            //example abca ans is 3..initla a 0 b 1 c 2
            //ans=0+1
            //now right goes to 3rd index a changes to 3..so a 3 b 1 c 2 
            //ans=0+1+2, so its better to update itheinex everytime
        }
        return ans;
    }
}