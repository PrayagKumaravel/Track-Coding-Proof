class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        //using powerset construction
        //n*2^n
        //since for nelemnts number of substes possible is 2^n and each subste can be represented using binary numbers...if binary is 011 then elemnts at 0th and 1st indewx are taken into xconsideration...which is if ith bit is setbit then take ith index elemnnt into that partivulare subset..so possible subset is 2^n therefore fir genearte 2^n numbers for work on by checking it sbits
        //from 0 to 2^n -1 since null set to all elemnts
        List<List<Integer>> pr=new ArrayList<>();
        for(int i=0;i<(1<<nums.length);i++){
            List<Integer> temp=new ArrayList<>();
            for(int j=0;j<nums.length;j++){
                if(((i>>j)&1)==1){
                    temp.add(nums[j]);
                }
            }
            pr.add(temp);
        }
        return pr;
    }
}