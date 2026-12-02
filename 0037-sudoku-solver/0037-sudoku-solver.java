class Solution {
    public void solveSudoku(char[][] board) {
        //at every place can place 1 to 9..but before placing check whether its in same subgrid ot col or row..fior tat maintina hashings
        //i can be from 0 to n*n -1 where row is i/n and col is i%n
        //every row can have  10 elemnts therefore to maintain hash for everyrow possible digit use n rows and 10 column array for rowhash..like wise for column and grid
        //every row -> check 0 to 9 [9][10]
        //every column -> chec k 0 to 9 [9][10]
        //for every grid ->? check 0 to 9 [9][10]
        int[][] rowhash=new int[9][10];
        int[][] columnhash=new int[9][10];
        int[][] gridhash=new int[9][10];
        for(int i=0;i<board.length;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]!='.'){
                    int val=board[i][j]-'0';
                    rowhash[i][val]=1;
                    columnhash[j][val]=1;
                    gridhash[(3*(i/3))+(j/3)][val]=1;//
                    //row/3 gievs ifor grid , column/3 gives column for grid
                    //gird is row/3 *3 + col/3 of grids 
                }
            }
        }
        recurse(board,0,rowhash,columnhash,gridhash);
    }
    public boolean recurse(char[][] board,int i,int[][] rowhash,int[][] columnhash,int[][] gridhash){
        if(i==81){
            //answer got
            return true;
        }
        int row=i/9;
        int col=i%9;
        if(board[row][col]!='.'){
            return recurse(board,i+1,rowhash,columnhash,gridhash);
        }
        for(int val=1;val<=9;val++){
            if(canplace(val,row,col,rowhash,columnhash,gridhash)){
                rowhash[row][val]=1;
                columnhash[col][val]=1;
                gridhash[(3*(row/3))+(col/3)][val]=1; //
                board[row][col]=(char)('0'+val);
                if(recurse(board,i+1,rowhash,columnhash,gridhash)){
                    return true;
                }
                board[row][col]='.';
                rowhash[row][val]=0;
                columnhash[col][val]=0;
                gridhash[(3*(row/3))+(col/3)][val]=0;
            }
        }
        return false;
    }
    public boolean canplace(int val,int row,int col,int[][] rowhash,int[][] columnhash,int[][] gridhash){
        if(rowhash[row][val]==1){
            return false;
        }
        if(columnhash[col][val]==1){
            return false;
        }
        if(gridhash[(3*(row/3))+(col/3)][val]==1){//
            return false;
        }
        return true;
    }
}