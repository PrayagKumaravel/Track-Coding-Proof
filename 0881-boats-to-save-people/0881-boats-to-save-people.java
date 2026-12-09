class Solution {
    public int numRescueBoats(int[] nums, int limit) {
        //atmost 2 peoples
        //pair up two peoples
        Arrays.sort(nums);
        int i=0,j=nums.length-1;
        int boats=0;
        while(i<j){
            int sum=nums[i]+nums[j];
            if(sum<=limit){
                i++;
                j--;
                boats++;
            }
            else if(sum-nums[i]<=limit){
                j--;
                boats++;
            }
            else if(sum-nums[j]<=limit){
                i++;
                boats++;
            }
        }
        if(i==j){
            boats++;
        }
        return boats;
    }
    
}