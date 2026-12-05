class Solution {
    public int trap(int[] height) {
        //calculatr water on every top
        //find next most greater and prev most greater //bevase only those will affect the asnwer..then smaller will affect the answer..so at ith i can store smaller - arr[i] units.
        //use two pointer opimal for n pass solution
        int i=0,j=height.length-1;
        int ans=0;
        int leftmax=Integer.MIN_VALUE;
        int rightmax=Integer.MIN_VALUE;
        //reasoning comes from obervation
        while(i<=j){
            rightmax=Math.max(rightmax,height[j]);
            leftmax=Math.max(leftmax,height[i]);
            if(leftmax<rightmax){
                //if leftmax is < rightmax..then evem if a greater than rightmax exist or deosnt exist between i and j..ith is the only one that will affect teh water above ith building
                ans+=(leftmax-height[i]);
                i++;
            }
            else{
                //if rightmax<= leftmax then even if a smaller or larger height exiusts between i and j..rigthmax is onky one hwich gonna affect t he jth building top water...since rigthmax< left maxers -> left max or even some max between i and j ...// this comes by obersving
                ans+=(rightmax-height[j]); 
                j--;
            }
        }
        return ans;
    }
}