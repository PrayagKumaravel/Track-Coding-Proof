class Solution {
    public double myPow(double x, int n) {
        //if n is odd -> n= n-1 +1(x) 
        //if n is even -> n=2* n/2
        return n<0?(1/power(x,Math.abs((long)n))):power(x,(long)n);
    }
    //posibility of overfow since min is -2^31 and max is 2^31 -1 when i take mod of min value it ogoes above max  value of integerr
    public double power(double x,long n){
        if(n==0){
            return 1.0;
        }
        if(n%2==0){
            n=n/2;
            return power(x*x,n);//power got divided by 2 so x becomes x^2
        }
        return x*power(x,n-1);//1 x is muitpled
    }

}