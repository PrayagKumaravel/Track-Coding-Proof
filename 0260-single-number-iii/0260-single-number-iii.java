class Solution {
    public int[] singleNumber(int[] nums) {
        int xor=0;
        for(int x:nums){
            xor^=x;
        }
        int index=-1;
        for(int i=0;i<32;i++){
            if(((xor>>i)&1)==1){
                index=i;
                break;
            }
        }
        int ans=0;
        for(int x:nums){
            if(((x>>index)&1)==1){
                ans^=x;
            }
        }
        return new int[]{ans,xor^ans};
    }
}