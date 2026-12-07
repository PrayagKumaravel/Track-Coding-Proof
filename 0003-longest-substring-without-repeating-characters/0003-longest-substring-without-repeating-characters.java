class Solution {
    public int lengthOfLongestSubstring(String s) {
        //increase window
        //if right has already presety at index j , where j >=left then make left to  j+1 becuase i must avoid duplicates and oly window start sfrom j+1 to right i can aoid duplicates..so shrink window lke that...ans alwys track last see n index of char since may be a char at 0 and 7 now again i see it at 10th ans my windoe is from 6 to 10 , this its duplicate since 7th index is present..so only if i have trracked about last seen i can easily escape from duplicate
        int left=0;
        int[] hash=new int[256];
        for(int i=0;i<256;i++){
            hash[i]=-1;
        }
        //cehck duplicat eindex for right entry alweays 
        int max=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(hash[ch]!=-1){
                if(hash[ch]>=left){ // if duplicate at kth which is >=left then left=j+1
                    left=hash[ch]+1;
                }
            }
            hash[ch]=right;
            max=Math.max(max,right-left+1);
        }
        return max;
    }
}