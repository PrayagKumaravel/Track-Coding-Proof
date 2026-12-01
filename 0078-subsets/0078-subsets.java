class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> pr=new ArrayList<>();
        recurse(nums,0,new ArrayList<>(),pr);
        return pr;
    }
    public void recurse(int[] nums,int i,List<Integer> temp,List<List<Integer>> pr){
        if(i==nums.length){
            pr.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[i]);
        recurse(nums,i+1,temp,pr);
        temp.remove(temp.size()-1);
        recurse(nums,i+1,temp,pr);
    }
}