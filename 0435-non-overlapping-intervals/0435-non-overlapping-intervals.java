class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        //if i allocate more non overapping then reamining is to be removed
        //how can i allocate more ? if i allocte early endiong intervals, then im left with more timing, which gives me soace to alloczate more
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        //alocating early ending intervlas -> gives more leftover time for further allocation
        int start=intervals[0][0];
        int end=intervals[0][1];
        int count=1;
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]>=end){
                //can allocate 
                start=intervals[i][0];
                end=intervals[i][1];
                count++;
            }
        }
        return intervals.length-count;
    }
}