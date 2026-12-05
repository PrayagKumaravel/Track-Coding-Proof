class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        //prev is + and curr is -
        Stack<Integer> pr=new Stack<>();
        for(int i=0;i<asteroids.length;i++){
            boolean flag=false;
            while(!pr.isEmpty() && pr.peek()>0 && asteroids[i]<0){
                if(pr.peek()>Math.abs(asteroids[i])){
                    flag=true;
                    break;
                }
                else if(pr.peek()==Math.abs(asteroids[i])){
                    flag=true;
                    pr.pop();
                    break;
                }
                pr.pop();
            }
            if(!flag){
                pr.push(asteroids[i]);
            }
        }
        int i=pr.size()-1;
        int[] ans=new int[pr.size()];
        while(!pr.isEmpty()){
            ans[i]=pr.pop();
            i--;
        }
        return ans;
    }
}