class Solution {
    public int countPrimes(int n) {
        if(n==0 || n==1){
            return 0;
        }
        int[] hash=new int[n];
        hash[0]=1;
        hash[1]=1;
        for(int i=2;i<n;i++){
            if(hash[i]==0){
                for(long j=i*(long)i;j<n;j+=i){
                    hash[(int)j]=1;
                }
            }
        }
        int count=0;
        for(int x:hash){
            if(x==0){
                count++;
            }
        }
        return count;
    }
}