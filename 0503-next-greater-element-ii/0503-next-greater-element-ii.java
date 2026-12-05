class Solution {
    public int[] nextGreaterElements(int[] nums) {
        //circukar array of n -> 2n (double the array to make it as normal array)
        //for 2n -1 to n no need to stoire answer  just do monotonic behaviour..bur for n-1 to 0 store answer answer
        Stack<Integer> pr=new Stack<>();
        int[] ans=new int[nums.length];
        for(int i=(2*nums.length)-1;i>=0;i--){
            while(!pr.isEmpty() && nums[i%nums.length]>=pr.peek()){
                //peek cant be an answer so pop it out
                pr.pop();
                //nums[j]>peek then peek is not the greater element so pop out
            }
            if(pr.isEmpty() && i<nums.length){
                ans[i]=-1;
            }
            else if(i<nums.length){
                ans[i]=pr.peek();
            }
            //ith can be an answer for upcoming so store it
            pr.push(nums[i%nums.length]);
        }
        return ans;
    }
}