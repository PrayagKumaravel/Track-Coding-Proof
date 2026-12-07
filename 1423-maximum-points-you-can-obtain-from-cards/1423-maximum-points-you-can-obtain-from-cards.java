class Solution {
    public int maxScore(int[] cardPoints, int k) {
        // k from top 0 from bottom 
        //k-1 from top 1 form bottom 
        //finally 0 from top and k from bottom
        //simple think opf card deck
        //therefore k szed window at top , 0 size at bottom
        //finally 0 sze at top and k size at bottom
        int max=0;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=cardPoints[i];
        }
        max=Math.max(max,sum);
        int top=k-1;
        int bottom=cardPoints.length-1;
        while(top>=0){
            sum-=cardPoints[top];
            sum+=cardPoints[bottom];
            top--;
            bottom--;
            max=Math.max(max,sum);
        }
        return max;
    }
}