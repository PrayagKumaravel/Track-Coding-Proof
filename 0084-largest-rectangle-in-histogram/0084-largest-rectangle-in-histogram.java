class Solution {
    public int largestRectangleArea(int[] heights) {
        //ith can contribute completely with height arr[i] , untill i find the next smaller and prev smaller
        int[] next=nextsmaller(heights);
        int[] prev=prevsmaller(heights);
        int max=0;
        for(int i=0;i<heights.length;i++){
            //every bar contribution is from prevsaller +1 to nest smaller -1
            int length=(next[i]-1)-(prev[i]+1)+1;
            int area=length*heights[i];//length * breadth (where breadht is height of curr bar here, since caluclte are contribution of current blockwtihs smae size)
            max=Math.max(max,area);
        }
        return max;
    }
    public int[] nextsmaller(int[] heights){
        Stack<Integer> pr=new Stack<>();
        int[] ans=new int[heights.length];
        for(int i=heights.length-1;i>=0;i--){
            while(!pr.isEmpty() && heights[i]<=heights[pr.peek()]){
                pr.pop();
            }
            if(pr.isEmpty()){
                ans[i]=heights.length;
            }
            else{
                ans[i]=pr.peek();
            }
            pr.push(i);
        }
        return ans;
    }
    public int[] prevsmaller(int[] heights){
        Stack<Integer> pr=new Stack<>();
        int[] ans=new int[heights.length];
        for(int i=0;i<heights.length;i++){
            while(!pr.isEmpty() && heights[i]<=heights[pr.peek()]){
                pr.pop();
            }
            if(!pr.isEmpty()){
                ans[i]=pr.peek();//no prv smaller assuming it to be at -1 index
            }
            else{
                ans[i]=-1;
            }
            pr.push(i);
        }
        return ans;
    }
}