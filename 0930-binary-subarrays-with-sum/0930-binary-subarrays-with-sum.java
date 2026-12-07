class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        //subarray with sum exactly k which can be done with prefix sum easilty , but to avid spaceltes truy window function
        //normal window failing case -> 0,0,0,1,1 an dsum is 2
        return subarraysumlessthanorequal(nums,goal) - subarraysumlessthanorequal(nums,goal-1);
    }
    public int subarraysumlessthanorequal(int[] nums,int goal){
        if(goal==-1){
            return 0;
        }
        int left=0;
        int sum=0;
        int count=0;
        for(int right=0;right<nums.length;right++){
            sum+=nums[right];
            while(sum>goal){
                sum-=nums[left];
                left++;
            }
            count+=(right-left+1);
        }
        return count;
    }

}