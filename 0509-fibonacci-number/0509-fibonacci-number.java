class Solution {
    public int fib(int n) {
        //using dp
        int[] dp=new int[n+1];
        for(int i=0;i<dp.length;i++){
            dp[i]=-1;
        }
        return work(n,dp);
    }
    public int work(int n,int[] dp){
        if(n==0 || n==1){
            return n;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        dp[n]=work(n-1,dp)+work(n-2,dp);
        return dp[n];
    }
}