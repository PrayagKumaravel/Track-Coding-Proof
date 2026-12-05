class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        //num1 is a subset of nums2..there every in 1 exsits in2
        //breute-> find j and find next greater verytime -> n^3 
        //optimal-0> precompute  next grater for all in nums2 at once and when i matches j return answer n^2 since precomputed nextgreater is returned

        //since for jth im ion need of data about j+1 to n-1..i do backward traversal
        //every in 1 is in 2
        Stack<Integer> pr=new Stack<>();
        int[] ans=new int[nums2.length];
        for(int j=nums2.length-1;j>=0;j--){
            while(!pr.isEmpty() && nums2[j]>pr.peek()){
                pr.pop();
            }
            if(pr.isEmpty()){
                ans[j]=-1;
            }
            else{
                ans[j]=pr.peek();
            }
            pr.push(nums2[j]);
        }
        int[] answer=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    answer[i]=ans[j];
                    break;
                }
            }
        }
        return answer;
    }
}