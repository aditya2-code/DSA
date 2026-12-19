class Solution {
    public void solveSudoku(char[][] board) {
        solve(0,0,board);
    }

    public boolean solve(int r, int c, char[][] board){
        if(r== 9){
            return true;
        }
        int nr = r;
        int nc = c+1;
        if(nc == 9){
            nr++;
            nc = 0;
        }
        if(board[r][c] == '.'){
            for(char i = '1'; i<='9'; i++){
                if(isValid(board,i,r,c)){
                    board[r][c] = i;
                    if(solve(nr,nc,board)){
                        return true;
                    }
                    board[r][c] = '.';
                }
            }
        }else{
            if(solve(nr,nc,board)) return true;
        }
        return false;
    }
    public boolean isValid(char[][]board,char val, int r, int c){
        for(int i = 0; i< 9; i++){
            if(board[i][c] == val || board[r][i]==val){
                return false;
            }
        }
        int rs = (r/3)*3;
        int cs = (c/3)*3;
        for(int i = rs; i< rs+3; i++){
            for(int j = cs; j<cs+3; j++){
                if(board[i][j]==val){
                    return false;
                }
            }
        }
        return true;
    }
}