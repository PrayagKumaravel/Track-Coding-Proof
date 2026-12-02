class Solution {
    public boolean exist(char[][] board, String word) {
        //multi source backtracking
        //traverse , find first char of word in matrix then apply dfs or bfs 
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[i].length;j++){
                if(board[i][j]==word.charAt(0)){
                    if(dfs(board,word,i,j,0)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean dfs(char[][] board,String word,int i,int j,int index){
        if(index==word.length()){
            return true;
        }
        if(i<0 || i>=board.length || j<0 || j>=board[i].length){
            return false;
        }
        if(board[i][j]=='.'){
            return false;
        }
        if(board[i][j]!=word.charAt(index)){
            return false;
        }
        char x=board[i][j];
        board[i][j]='.';
        if(dfs(board,word,i+1,j,index+1)){
            return true;
        }
        if(dfs(board,word,i,j-1,index+1)){
            return true;
        }
        if(dfs(board,word,i-1,j,index+1)){
            return true;
        }
        if(dfs(board,word,i,j+1,index+1)){
            return true;
        }
        board[i][j]=x;
        return false;
    }
}