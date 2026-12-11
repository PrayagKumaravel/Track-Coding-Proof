class Solution {
    public int findContentChildren(int[] g, int[] s) {
        //giving just greater size or equal  to greedy factor will result in maximum allocation
        //giving 5 to greedy factor 4 leaves us spcae for 7 to be allocated for 6...but gigivng gigivng 7 to 4 , then for 6 i cant alloct 5...
        //allocate immediate >= factor
        //sort the array and two pointers..why sort? since on sorting -> i get monotonic order that  helps to deal with easy fiding cookie
        Arrays.sort(g);
        Arrays.sort(s);
        int i=0;
        int j=0;
        //why from 0, to find immediatley equal or greater
        while(i<g.length && j<s.length){
            if(g[i]>s[j]){
                j++;
            }
            else{
                i++;
                j++;
            }
        }
        return i;
    }
}