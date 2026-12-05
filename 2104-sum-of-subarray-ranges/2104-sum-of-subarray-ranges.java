class Solution {
    public long subArrayRanges(int[] nums) {
        //total contributions of ith as larger - smaller gives result
        //find prev smaller or equal and next smaller
        //find prev greater or eqal and next greater
        int[] prevs=prevsmallerorequal(nums);
        int[] prevg=prevgreaterorequal(nums);
        int[] nexts=nextsmaller(nums);
        int[] nextg=nextgreater(nums);
        long total=0l;
        for(int i=0;i<nums.length;i++){
            long x=(long)prevs[i];
            long y=(long)nexts[i];
            long a=(long)prevg[i];
            long b=(long)nextg[i];
            long largecontri=(long)nums[i]*((i-a)*(b-i));
            long smallcontri=(long)nums[i]*((i-x)*(y-i));
            total+=(largecontri-smallcontri);
        }
        return total;
    }
    public int[] prevsmallerorequal(int[] arr){
        int[] ans=new int[arr.length];
        Stack<Integer> pr=new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!pr.isEmpty() && arr[pr.peek()]>arr[i]){
                pr.pop();
            }
            if(pr.isEmpty()){
                //np [rev smaller or wausl so assume it to exiost ate -1]
                // i-x=i+1therefore x=-1
                ans[i]=-1;
            }
            else{
                ans[i]=pr.peek();
            }
            pr.push(i);
        }
        return ans;
    }

    public int[] nextsmaller(int[] arr){
        int[] ans=new int[arr.length];
        Stack<Integer> pr=new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!pr.isEmpty() && arr[pr.peek()]>=arr[i]){
                pr.pop();
            }
            if(pr.isEmpty()){
                ans[i]=arr.length;
                //sinve assuming answer at n
            }
            else{
                ans[i]=pr.peek();
            }
            pr.push(i);
        }
        return ans;
    }

    public int[] prevgreaterorequal(int[] arr){
        int[] ans=new int[arr.length];
        Stack<Integer> pr=new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!pr.isEmpty() && arr[pr.peek()]<arr[i]){
                pr.pop();
            }
            if(pr.isEmpty()){
                //np [rev smaller or wausl so assume it to exiost ate -1]
                // i-x=i+1therefore x=-1
                ans[i]=-1;
            }
            else{
                ans[i]=pr.peek();
            }
            pr.push(i);
        }
        return ans;
    }
    public int[] nextgreater(int[] arr){
        int[] ans=new int[arr.length];
        Stack<Integer> pr=new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!pr.isEmpty() && arr[pr.peek()]<=arr[i]){
                pr.pop();
            }
            if(pr.isEmpty()){
                ans[i]=arr.length;
                //sinve assuming answer at n
            }
            else{
                ans[i]=pr.peek();
            }
            pr.push(i);
        }
        return ans;
    }
}