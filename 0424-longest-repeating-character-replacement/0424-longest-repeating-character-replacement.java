class Solution {
    public int characterReplacement(String s, int k) {
        //at k changes -> make everything in a subarray to same
        //idea is total is n -> x is highest frequency umber of some char
        //instad of changing everything to some particular , what if i change all the characters to the higher frequency character , this is the optimal way of  changing right
        //example -> change aaaabbc to z takes 7 changes but to a it takes 3 changes alone
        int left=0;
        int[] hash=new int[26];
        int maxlen=0;
        int maxfreq=0;
        for(int right=0;right<s.length();right++){
            hash[s.charAt(right)-'A']++;
            maxfreq=Math.max(maxfreq,hash[s.charAt(right)-'A']);
            while(right-left+1-maxfreq > k){ // maxfreq+ changes = n ...therefore if total-maxfreq > k ten number of changes required s  k so shirnk the window
                hash[s.charAt(left)-'A']--;
                int max=0;
                for(int i=0;i<26;i++){
                    max=Math.max(max,hash[i]);
                }
                maxfreq=max;
                left++;
            }
            maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}