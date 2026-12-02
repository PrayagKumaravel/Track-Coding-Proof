class Solution {
    public List<List<Integer>> permute(int[] nums) {
        //order matters 
        // at ith i can have jth..thwn swap itha nd jth....and next call at i+1
        //but why i+1th , after swapping tith and jth...thei+1 can be filled with i+1 to n-1 elents...basically except jth the elemnt from ith to n-1 in origignal..which is after swapping excpth ith from i to n-1 which is i+1 to n-1
        List<List<Integer>> pr=new ArrayList<>();
        recurse(0,nums,new ArrayList<>(),pr);
        return pr;
    }
    public void recurse(int i,int[] nums,List<Integer> temp,List<List<Integer>> pr){

        if(i==nums.length){
            pr.add(new ArrayList<>(temp));
            return;
        }
        //at ith i can have anyhing from i to n-1
        for(int j=i;j<nums.length;j++){
            temp.add(nums[j]);
            //taking jth then for next level i can be everything from i top n-1 except..but taverse ccause extra tiome..so i use swap logic to swap jth and ith..then not next level cna have elements from i+1 to n-1..basically otiginal jth ix not valid for next..so if i swap woth ith..now i beomes invalid 
            int a=nums[i];
            nums[i]=nums[j];
            nums[j]=a;
            recurse(i+1,nums,temp,pr);
            a=nums[i];
            nums[i]=nums[j];
            nums[j]=a;
            temp.remove(temp.size()-1);
        }
    }
}