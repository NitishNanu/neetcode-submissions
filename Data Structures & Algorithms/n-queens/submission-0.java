class Solution {
    List<List<String>> ans;
    public List<List<String>> solveNQueens(int n) {
        ans = new ArrayList<>();
        int[][] board = new int[n][n];
        solve(0,n,board);

        return ans;
    }

    public void solve(int col, int n, int[][] board){
        if(col == n){
            List<String> res = new ArrayList<>();
            for(int i=0;i<n;i++){
                StringBuilder sb = new StringBuilder();
                for(int j=0;j<n;j++){
                    if(board[i][j] == 1){
                        sb.append('Q');
                    }
                    else{
                        sb.append('.');
                    }
                }
                res.add(sb.toString());
            }
            ans.add(new ArrayList<>(res));
            return;
        }

        for(int i=0;i<n;i++){
            if(isSafe(i,col,n,board)){
                board[i][col] = 1;
                solve(col+1,n,board);
                board[i][col] = 0;
            }
        }
    }

    public boolean isSafe(int row, int col, int n, int[][] board){
        for(int i=1;row-i>=0;i++){
            if(board[row-i][col] == 1) return false;
        }
        for(int i=1;col-i>=0;i++){
            if(board[row][col-i] == 1) return false;
        }
        for(int i=1;row-i>=0 && col-i>=0;i++){
            if(board[row-i][col-i] == 1) return false;
        }
        for(int i=1;row+i<n && col-i>=0;i++){
            if(board[row+i][col-i] == 1) return false;
        }
        return true;
    }
}
