class Solution {
    public boolean isPowerOfFour(int n) {
        if(n<=0){
            return false;
        }
        for(int i=0;i<32;i++){
            if(i%2!=0){
                if((n&(1<<i))!=0){
                    return false;
                }
            }
        }
        return n>0 && ((n&(n-1))==0);
    }
}