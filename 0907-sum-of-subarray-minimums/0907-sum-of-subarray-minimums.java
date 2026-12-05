class Solution {
    public int sumSubarrayMins(int[] arr) {
        //instead of caluclation minimum for every subarray -> n^3 or even n^2 
        //try finding the constribution of eveery element -> 2n
        //ith will contribute untill i see next smaller and prev smaller or equal
        //contributuon s between oprev smaler or equal +1 to smaler -1
        //if prev smaller alonwe taken then what about equal..then i may count the subarray twice..exmple -> 2,3,4,2,1 in this 2,3,4,2 will be taken while stainding at 0th and 2,3,4,2 will be taken agin while standingh at 3rd..so take ubtill next smaller exclude, untill prev smaler or equals(exclude)
        int[] prev=prevSmallerorEqual(arr);
        int[] next=nextsmaller(arr);
        int mod=1000000007;
        long total=0;
        for(int i=0;i<arr.length;i++){
            long x=(long)prev[i];
            long y=(long)next[i];
            //number of contribution is (left length )*rigt length
            //_ _ _ x _ _ _ 
            //4 * 4 
            long number=(((i-x)%mod)*((y-i)%mod))%mod;
            total=((total%mod)+((number%mod)*arr[i]))%mod;
        }
        return (int)total;
    }
    public int[] prevSmallerorEqual(int[] arr){
        int[] ans=new int[arr.length];
        Stack<Integer> pr=new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!pr.isEmpty() && arr[pr.peek()]>arr[i]){
                pr.pop();//when peek > curr pop out 
            }
            if(pr.isEmpty()){
                ans[i]=-1; // since prev smaller or equal doesnpt exist i cominder it exist ata -1
            }
            else{
                ans[i]=pr.peek();
            }
            pr.push(i);
        }
        return ans;
    }
    public int[] nextsmaller(int[] arr){
        Stack<Integer> pr=new Stack<>();
        int[] ans=new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
            while(!pr.isEmpty() && arr[pr.peek()]>=arr[i]){
                pr.pop();
            }
            if(pr.isEmpty()){
                ans[i]=arr.length; // soce there is not next smaller i assume its gonna be at outside the array wehich is at nth index
            }
            else{
                ans[i]=pr.peek();///storing index a sit is required
            }
            pr.push(i);
        }
        return ans;
    }
}