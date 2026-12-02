class Solution {
    public boolean exist(char[][] board, String word) {
        //multi source backtracking
        //traverse , find first char of word in matrix then apply dfs or bfs 
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[i].length;j++){
                if(board[i][j]==word.charAt(0)){
                    if(dfs(board,word,i,j,new StringBuilder(),0)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean dfs(char[][] board,String word,int i,int j,StringBuilder temp,int index){
        if(word.equals(temp.toString())){
            return true;
        }
        if(index>=word.length()){
            return false;
        }
        if(i<0 || i>=board.length || j<0 || j>=board[i].length){
            return false;
        }
        if(board[i][j]=='.'){
            return false;
        }
        if(word.charAt(index)!=board[i][j]){
            return false;
        }
        temp.append(board[i][j]);
        //make visited
        char original=board[i][j];
        board[i][j]='.';
        if(dfs(board,word,i+1,j,temp,index+1)){
            return true;
        }
        if(dfs(board,word,i,j-1,temp,index+1)){
            return true;
        }
        if(dfs(board,word,i-1,j,temp,index+1)){
            return true;
        }
        if(dfs(board,word,i,j+1,temp,index+1)){
            return true;
        }
        board[i][j]=original;
        temp.deleteCharAt(temp.length()-1);
        return false;
    }
}