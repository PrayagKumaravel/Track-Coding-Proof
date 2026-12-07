class Solution {
    public int totalFruit(int[] fruits) {
        //substring of at max 2 charcter
        int[] hash=new int[fruits.length];
        int left=0;
        int max=0;
        int count=0;
        for(int right=0;right<fruits.length;right++){
            int a=fruits[right];
            if(hash[a]==0){
                count++;
            }
            hash[a]++;
            while(count>2){
                hash[fruits[left]]--;
                if(hash[fruits[left]]==0){
                    count--;
                }
                left++;
            }
            max=Math.max(max,right-left+1);
        }
        return max;
    }
}