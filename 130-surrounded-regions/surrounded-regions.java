class Solution {
    void dfs(int row,int col,int[][]visited,char[][]board,int[] dR,int[] dC){
        int n=board.length;
        int m=board[0].length;
        visited[row][col]=1;

        for(int i=0;i<4;i++){
            int nRow=row+dR[i];
            int nCol=col+dC[i];

            if(nRow>=0 && nCol>=0 && nRow<n && nCol<m && 
            visited[nRow][nCol]==0 && board[nRow][nCol]=='O'){
                dfs(nRow,nCol,visited,board,dR,dC);
            }
        }
    }
    public void solve(char[][] board) {
        int[] deltaRow={-1,0,1,0};
        int[] deltaCol={0,1,0,-1};
        int m=board[0].length;
        int n=board.length;
        int[][]visited=new int[n][m];

        for(int j=0;j<m;j++){
            if(visited[0][j]==0 && board[0][j]=='O'){
                dfs(0,j,visited,board,deltaRow,deltaCol);
            }
            if(visited[n-1][j]==0 && board[n-1][j]=='O'){
                dfs(n-1,j,visited,board,deltaRow,deltaCol);
            }
        }
        for(int i=0;i<n;i++){
            if(visited[i][0]==0 && board[i][0]=='O'){
                dfs(i,0,visited,board,deltaRow,deltaCol);
            }
            if(visited[i][m-1]==0 && board[i][m-1]=='O'){
                dfs(i,m-1,visited,board,deltaRow,deltaCol);
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(visited[i][j]==0 && board[i][j]=='O'){
                    board[i][j]='X';
                }
            }
        }
    }
}