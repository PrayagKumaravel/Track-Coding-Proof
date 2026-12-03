class Solution {
    public int countPrimes(int n) {
        if(n==0 || n==1){
            return 0;
        }
        int[] hash=new int[n];
        hash[0]=1;
        hash[1]=1;
        int count=0;
        for(int i=2;i<n;i++){
            if(hash[i]==0){
                count++;
                for(long j=i*(long)i;j<n;j+=i){
                    hash[(int)j]=1;
                }
            }
        }

        return count;
    }
}