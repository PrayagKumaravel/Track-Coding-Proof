class Solution {
    public int myAtoi(String s) {
        //using recursion
        return work(s,0,0l,false,false);
    }
    public int work(String s,int i,long ans,boolean first,boolean neg){
        long sum1=neg?-ans:ans;///tp  avoid overflow early without waiting to acheive the base case is case of all digits..the base is reaching n ..but what if he long got overflow then its a failure ..so fro every recursive evel i will be checking whther the curr ans is > max or < min in any is possibkl ethen immeditely return the answer..since the answer wont be changed./
        if(sum1>Integer.MAX_VALUE){
            return Integer.MAX_VALUE;
        }
        if(sum1<Integer.MIN_VALUE){
            return Integer.MIN_VALUE;
        }
        if(i==s.length()){
            long sum=neg?-ans:ans;
                return sum>Integer.MAX_VALUE?Integer.MAX_VALUE:sum<Integer.MIN_VALUE?Integer.MIN_VALUE:(int)sum;
        }
        if(s.charAt(i)==' '){
            if(first){
                long sum=neg?-ans:ans;
                return sum>Integer.MAX_VALUE?Integer.MAX_VALUE:sum<Integer.MIN_VALUE?Integer.MIN_VALUE:(int)sum;
            }
            return work(s,i+1,ans,first,neg);
        }
        if(s.charAt(i)=='+'){
            if(first){
                long sum=neg?-ans:ans;
                return sum>Integer.MAX_VALUE?Integer.MAX_VALUE:sum<Integer.MIN_VALUE?Integer.MIN_VALUE:(int)sum;
            }
            return work(s,i+1,ans,true,neg);
        }
        if(s.charAt(i)=='-'){
            if(first){
                long sum=neg?-ans:ans;
                return sum>Integer.MAX_VALUE?Integer.MAX_VALUE:sum<Integer.MIN_VALUE?Integer.MIN_VALUE:(int)sum;
            }
            return work(s,i+1,ans,true,true);
        }
        if(s.charAt(i)<'0' || s.charAt(i)>'9'){
            long sum=neg?-ans:ans;
                return sum>Integer.MAX_VALUE?Integer.MAX_VALUE:sum<Integer.MIN_VALUE?Integer.MIN_VALUE:(int)sum;
        }
        ans=(ans*10)+(s.charAt(i)-'0');
        return work(s,i+1,ans,true,neg);
    }
}