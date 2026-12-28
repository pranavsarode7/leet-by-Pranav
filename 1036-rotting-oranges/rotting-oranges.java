class Pair{
    int row;
    int col;
    int tm;
    Pair(int row,int col,int tm){
        this.row=row;
        this.col=col;
        this.tm=tm;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int tm=0;
        int m=grid.length;
        int n=grid[0].length;
        Queue<Pair>q=new LinkedList<Pair>();
        int visited[][]=new int[m][n];
        int freshCount=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.add(new Pair(i,j,0));
                    visited[i][j]=2;
                }
                else{
                    visited[i][j]=0;
                }
                if(grid[i][j]==1){
                    freshCount++;
                }
            }
        }
        int deltaRow[]={-1,0,1,0};
        int[] deltaCol={0,1,0,-1};
        int count=0;
        while(!q.isEmpty()){
            int r=q.peek().row;
            int c=q.peek().col;
            int t=q.peek().tm;
            tm=Math.max(tm,t);
            q.remove();
            for(int i=0;i<4;i++){
                    int nRow=r+deltaRow[i];
                    int nCol=c+deltaCol[i];
                    if(nRow>=0 && nCol>=0 && nRow<m && nCol<n && visited[nRow][nCol]==0 && grid[nRow][nCol]==1){
                        visited[nRow][nCol]=2;
                        q.add(new Pair(nRow,nCol,t+1));
                        count++;
                    }
                
            }
            
        }
        if(count!=freshCount){
                return -1;
            }
        return tm;
    }
}