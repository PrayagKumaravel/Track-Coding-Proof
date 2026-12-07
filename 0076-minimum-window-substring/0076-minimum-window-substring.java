class Solution {
    public String minWindow(String s, String t) {
        //every in t i sin s, find min window in s
        //hash freq of t, decrement freq of s...when on decreasing hashis all <=0 then this window is possible so hsirnk from left and track min always ..when any hash goes >0 expan dthe windoe
        int[] hash=new int[256];
        int count=0;
        for(int i=0;i<t.length();i++){
            if(hash[t.charAt(i)]==0){
                count++;//distinct
            }
            hash[t.charAt(i)]++;

        }
        int left=0;
        int start=0,end=-1;
        int min=Integer.MAX_VALUE;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            hash[s.charAt(right)]--;
            if(hash[ch]==0){
                count--;//reduce distinct
            }
            while(count==0){
                if(right-left+1<min){
                    start=left;
                    end=right;
                    min=right-left+1;
                }
                hash[s.charAt(left)]++;
                if(hash[s.charAt(left)]==1){
                    count++;
                }
                left++;
            }
        }
        return s.substring(start,end+1);
    }
}