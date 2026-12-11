class Solution {
    public boolean lemonadeChange(int[] bills) {
        //costs is 5
        int five=0;
        int ten=0;
        int twenty=0;
        //i customer gives 10 -> give 5 back
        //customer gives 20 -> given 1 ten and 1 five, not 3 fives...since giving more fives to 20, will make me no change for 10rs
        for(int x:bills){
            if(x==10){
                ten++;
                if(five>0){
                    five--;
                }
                else{
                    return false;
                }
            }
            else if(x==20){
                twenty++;
                if(ten>0 && five>0){
                    ten--;
                    five--;
                }
                else if(five>=3){
                    five-=3;
                }
                else{
                    return false;
                }
            }
            else{
                five++;
            }
        }
        return true;
    }
}