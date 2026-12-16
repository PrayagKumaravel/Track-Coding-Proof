class Solution {
    public int longestSubarray(int[] nums) {
        int max=0;
        int lastindex=0;
        int lastindex2=nums.length-1;
        int left=0;
        int right=nums.length-1;
        int prefix=0;
        int suffix=0;
        int preprev=Integer.MIN_VALUE;
        int sufprev=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[nums.length-1-i]>sufprev){
                suffix++;
            }
            if(nums[i]<preprev){
                prefix++;
            }
            if(prefix>1){
                left=lastindex;
                preprev=nums[i-1];
                prefix--;
            }
            if(suffix>1){
                right=lastindex2;
                sufprev=nums[nums.length-i];
                suffix--;
            }
            if(nums[i]<preprev){
                lastindex=i;
            }
            else{
                preprev=nums[i];
            }
            if(nums[nums.length-i-1]>sufprev){
                lastindex2=nums.length-1-i;
            }
            else{
                sufprev=nums[nums.length-1-i];
            }
            max=Math.max(max,Math.max(i-left+1,right-(nums.length-1-i)+1));
        }
        return max;
    }
}