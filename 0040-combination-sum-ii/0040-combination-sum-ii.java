class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> pr=new ArrayList<>();
        recurse(candidates,0,target,new ArrayList<>(),pr);
        return pr;
    }
    public void recurse(int[] nums,int i,int target,List<Integer> temp,List<List<Integer>> pr){
        if(target==0){
            pr.add(new ArrayList<>(temp));
            return;
        }
        for(int j=i;j<nums.length;j++){
            if(j>i && nums[j]==nums[j-1]){
                continue;
            }
            if(nums[j]<=target){
                temp.add(nums[j]);
                recurse(nums,j+1,target-nums[j],temp,pr);
                temp.remove(temp.size()-1);
            }
        }

    }
}