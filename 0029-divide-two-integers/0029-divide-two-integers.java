class Solution {
    public int divide(int dividend, int divisor) {
        boolean neg=false;
        if(dividend<0 && divisor<0){
            neg=false;
        }
        else if(dividend<0 || divisor<0){
            neg=true;
        }
        long num=Math.abs((long)dividend);
        long deno=Math.abs((long)divisor);
        long ans=0l;
        while(deno<=num){
            int count=0;
            //removing parts in power of 2
            //if quoi is 7 then its 4 +2 parts
            while((deno<<(count+1))<=num){
                count++;
            }
            ans+=(1L<<count);//quo in parts of two
            num-=(deno<<count);//reduces by count parts of deno
        }
        if(neg){
            ans=-ans;
        }
        return (int)(ans<Integer.MIN_VALUE?Integer.MIN_VALUE:ans>Integer.MAX_VALUE?Integer.MAX_VALUE:ans);
    }
}