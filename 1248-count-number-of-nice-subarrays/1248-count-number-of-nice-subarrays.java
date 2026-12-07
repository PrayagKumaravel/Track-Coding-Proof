class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        //k odds
        //normal approach fails since 0,0,0,1,1 k=2 then ans for normal approach is 1 , but actual is 4..so use
        //exactly k = atmostk - atmostk-1
        return atmostK(nums,k)-atmostK(nums,k-1);
    }
    public int atmostK(int[] nums,int k){
        if(k==-1){
            return 0;
        }
        int left=0;
        int count=0;
        int ans=0;
        for(int right=0;right<nums.length;right++){
            count+=(nums[right]&1);
            while(count>k){
                count-=(nums[left]&1);
                left++;
            }
            ans+=(right-left+1);//since left to right , left+1 to right etc..till right or right can be formed newly..which is length of curernt window
        }
        return ans;
    }
}