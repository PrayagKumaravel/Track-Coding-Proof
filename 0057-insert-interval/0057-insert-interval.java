class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        //if incoming < curr put incoming and stop
        //if incoming > curr, put curr and go next
        //if icomin and curr overlaps start mergeing
        int i=0;
        List<int[]> ans=new ArrayList<>();
        while(i<intervals.length){
            if(newInterval[1]<intervals[i][0]){
                break;
            }
            else if(newInterval[0]>intervals[i][1]){
                ans.add(intervals[i]);
                i++;
            }
            else{
                int start=Math.min(intervals[i][0],newInterval[0]);
                int end=Math.max(intervals[i][1],newInterval[1]);
                int j=i+1;
                while(j<intervals.length){
                    if(intervals[j][0]<=end){
                        end=Math.max(end,intervals[j][1]);
                        j++;
                    }
                    else{
                        break;
                    }
                }
                ans.add(new int[]{start,end});
                while(j<intervals.length){
                    ans.add(intervals[j]);
                    j++;
                }
                i=j;
                return convert(ans);
            }
        }
        ans.add(newInterval);
        while(i<intervals.length){
            ans.add(intervals[i]);
            i++;
        }
        return convert(ans);
        
    }
    public int[][] convert(List<int[]> ans){
        int[][] arr=new int[ans.size()][];
        for(int i=0;i<ans.size();i++){
            arr[i]=ans.get(i);
        }
        return arr;
    }
}