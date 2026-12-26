class Solution {
    public int removeDuplicates(int[] nums) {
        int count=1;
        int j=1;
        while(j<nums.length){
            if(nums[j]==nums[j-1]){
                count++;
                if(count>2){
                    break;
                }
            }
            else{
                count=1;
            }
            j++;
        }
        int i=j-1;
        count--;
        while(j<nums.length){
            if(nums[j]==nums[i]){
                count++;
                if(count<=2){
                    swap(nums,i+1,j);
                    i++;
                }
                
            }
            else{
                count=1;
                swap(nums,i+1,j);
                i++;
            }
            j++;
        }
        return i+1;
    }
    public void swap(int[] nums,int i,int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}