class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> pr=new ArrayList<>();
        recurse(0,nums,new ArrayList<>(),pr);
        return pr;
    }
    public void recurse(int i,int[] nums,List<Integer> temp,List<List<Integer>> pr){
        if(i==nums.length){
            pr.add(new ArrayList<>(temp));
            return;
        }
        //this never exceutes when i>=n so when i==n the above base case qwi;; be done and it comes to loop , the loop wont executes and the curr call ends and return s back..either this or i can use return after storing also
        HashSet<Integer> used=new HashSet<>();
        for(int j=i;j<nums.length;j++){
            if((j>i && nums[j]==nums[j-1])||used.contains(nums[j])){
                continue;//skipping duplcate ssince place same x at ith position multiple times gives same answer..
            }
            used.add(nums[j]);
            temp.add(nums[j]);
            swap(i,j,nums);//as im taking jth for ith opsition swap i and jth since for nect positon i can be anything from curren i to n-1 except j..so if i search those aggain by mainting ds , i consume space..so better swap the no valid j with valid i...this make the ith after swapping as invalid and jth as valid...so i+1 to nu-1 is now valid..go for i+1 as call
            recurse(i+1,nums,temp,pr);
            swap(i,j,nums);//revert back
            temp.remove(temp.size()-1);
        }
    }
    public void swap(int i,int j,int[] nums){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}