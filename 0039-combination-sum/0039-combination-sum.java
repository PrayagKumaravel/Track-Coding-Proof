class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        //taking itht then net canbr from i+1 to last why not from oth since...ith and th is nothing bu t-0th + ith
        //same combnation
        List<List<Integer>> pr=new ArrayList<>();
        recurse(candidates,target,0,new ArrayList<>(),pr);
        return pr;
    }
    public void recurse(int[] nums,int target,int i,List<Integer> temp,List<List<Integer>> pr){
        if(target<0){
            return;
        }
        if(i==nums.length){
            if(target==0){
                pr.add(new ArrayList<>(temp));
            }
            return;
        }
        //mulitple selction of same is allwoed
        //select untill target goes below nums[i]
        if(nums[i]<=target){
            temp.add(nums[i]);
            recurse(nums,target-nums[i],i,temp,pr);
            temp.remove(temp.size()-1);
        }
        recurse(nums,target,i+1,temp,pr);
        //if possivble take and go to same, and oncoming back go without taking..otheriwse fdirectkly go without takling
        //take not take pattern
    }
}