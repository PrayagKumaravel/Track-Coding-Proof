class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        //alarger contributes
        //if incoimng >= peek the pop outs peeks since incoming gonna contribute
        //if incoming < peek then this is not the maximum for current, but it can be maximum for upcomg so push it
        //if front index < left the remove frnt from consideration
        //alwasy answer or max exist  at front
        //use deque since opr required on both front and bacl..
        //front pop, back pop, back push, front peek
        //so deque ds is better
        Deque<Integer> pr=new ArrayDeque<>();
        for(int i=0;i<k;i++){
            while(!pr.isEmpty() && nums[i]>=nums[pr.peekLast()]){
                pr.removeLast();//since incoming gonna contribute than this
            }
            pr.offerLast(i);// incoming can be the answer for current or future
        } 
        int[] ans=new int[nums.length-k+1];
        int left=0;
        ans[left]=nums[pr.peekFirst()];
        for(int right=k;right<nums.length;right++){
            left++;
            if(pr.peekFirst()<left){//not consideration
                pr.removeFirst();
            }
            while(!pr.isEmpty() && nums[right]>=nums[pr.peekLast()]){
                //so if incoming is >= then peeks then incoming gonna contribute as max instread of those smaller peeeks from now onwards
                pr.removeLast();
            }
            pr.offerLast(right);
            ans[left]=nums[pr.peekFirst()];
        }
        return ans;
        //if incoming >= peeks then from now on the incoming goona be cotributingh istad o those smaller peeks
    }
}