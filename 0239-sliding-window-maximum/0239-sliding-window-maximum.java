class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        //monotonic decreasing dequeu...since from front on window change, and push from back  and also pop from back when incoming > peek()
        //when larger value comes in then that will be contribution when compared to pre in stack so pollthose out..means if incoming is >= peek then that will contribute  so pop out ..if incoming is < this might contribte later 
        Deque<Integer> pr=new ArrayDeque<>();
        int sum=0;
        for(int i=0;i<k;i++){
            while(!pr.isEmpty() && nums[i]>=nums[pr.peekLast()]){
                pr.removeLast();
            }
            pr.offerLast(i);
        }
        int left=0;
        int[] ans=new int[nums.length-k+1];
        ans[left]=nums[pr.peekFirst()];
        for(int right=k;right<nums.length;right++){
            left++;
            if(pr.peekFirst()<left){
                pr.removeFirst();
            }
            while(!pr.isEmpty() && nums[right]>nums[pr.peekLast()]){
                pr.removeLast();
            }
            pr.offerLast(right);
            ans[left]=nums[pr.peekFirst()];
        }
        return ans;
    }
}