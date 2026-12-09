class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        /*numChildren++;
        if(numChildren<=numAdults){
            return (((numChildren+7)/8)-1)*5;
        }
        int ans=Math.min(numAdults/4,numChildren/8)-1;
        int parts=(numAdults/4);
        numAdults%=4;
        numChildren-=(parts*8);
        if(numChildren==0){
            return ans * 5;
        }
        numChildren-=(4-numAdults+8);
        ans++;
        if(numChildren<=0){
            return (ans)*5;
        }
        int removable=(4-numAdults+8);
        return (ans+((numChildren+removable-1)/removable))*5;*/
        int i=0;
        numChildren++;
        while(numChildren!=0){
            numChildren-=8;
            numAdults-=4;
            if(numAdults<0){
                numChildren+=numAdults;
                numAdults=0;
            }
            if(numChildren<=0){
                return i*5;
            }
            i++;
        }
        return i*5;
    }
}