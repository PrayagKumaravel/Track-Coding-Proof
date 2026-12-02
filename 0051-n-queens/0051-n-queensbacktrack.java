class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<String> board=new ArrayList<>();
        StringBuilder row=new StringBuilder();
        for(int i=0;i<n;i++){
            row.append(".");
        }
        for(int i=0;i<n;i++){
            board.add(row.toString());
        }
        List<List<String>> pr=new ArrayList<>();
        recurse(0,n,board,pr,new int[2*n],new int[n],new int[2*n]);
        return pr;
    }
    public void recurse(int i,int n,List<String> board,List<List<String>> pr,int[] righthash,int[] columnhash,int[] lefthash){
        if(i==n){//place from 0 till n- , so store and return \
            pr.add(new ArrayList<>(board));
            return;
        }
        for(int col=0;col<n;col++){
            if(canplace(i,col,n,columnhash,righthash,lefthash)){
                columnhash[col]=1;
                righthash[i+col]=1;
                lefthash[col-i+n-1]=1;
                StringBuilder temp=new StringBuilder(board.get(i));
                temp.setCharAt(col,'Q');
                board.set(i,temp.toString());
                recurse(i+1,n,board,pr,righthash,columnhash,lefthash);
                temp.setCharAt(col,'.');
                board.set(i,temp.toString());
                columnhash[col]=0;
                righthash[i+col]=0;
                lefthash[col-i+n-1]=0;
            }
        }
    }
    public boolean canplace(int i,int j,int n,int[] col,int[] right,int[] left){
        if(col[j]==1){
            return false;
        }
        if(right[i+j]==1){
            return false;
        }
        if(left[j-i+n-1]==1){
            return false;
        }
        return true;
    }
}