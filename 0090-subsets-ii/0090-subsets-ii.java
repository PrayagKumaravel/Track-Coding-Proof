class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        //skip duplicates -> why?
        //since if aray is 1,1,2 then 1,2 can be formed by taking 0th and 2nd 
        //1,2 again can be formed by taling 1st and 2nd..so for the same index if  i choose the elemnt element agaon i may result in duplicate..so skip duplicates for the same index..but how??
        //sort the array to grop eelmnts...always first elent is sai d to bwee unique to talen..now if next elent is equasl to prev this its duplicate and i have excuted by having the same valkue at this index before and enerated..so i skip ti tto aoid duplicaton generatyion
        Arrays.sort(nums);
        List<List<Integer>> pr=new ArrayList<>();
        recurse(nums,0,new ArrayList<>(),pr);
        return pr;
    }
    public void recurse(int[] nums,int i,List<Integer> temp,List<List<Integer>> pr){
        //ith can be anything from i to n-1
        //then nexdt i+1th has to be from j+1 to n-1
        pr.add(new ArrayList<>(temp));
        for(int j=i;j<nums.length;j++){
            if(j>i && nums[j]==nums[j-1]){
                continue;
            }
            temp.add(nums[j]);
            recurse(nums,j+1,temp,pr);
            temp.remove(temp.size()-1);
        }
    }
}