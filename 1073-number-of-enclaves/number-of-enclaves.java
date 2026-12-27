class Pair{
    int r;
    int c;
    Pair(int r,int c){
        this.r=r;
        this.c=c;
    }
}
class Solution {
    public int numEnclaves(int[][] grid) {
        int rows=grid.length;
        int cols=grid[0].length;
        int[][]visited=new int[rows][cols];
        Queue<Pair>q=new LinkedList<Pair>();
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(i==0 || j==0 || i==rows-1 || j==cols-1){
                    if(grid[i][j]==1){
                        q.add(new Pair(i,j));
                        visited[i][j]=1;
                    }
                }
            }
        }
        while(!q.isEmpty()){
            int row=q.peek().r;
            int col=q.peek().c;
            q.remove();
            int[] deltaRow={-1,0,1,0};
            int[] deltaCol={0,1,0,-1};

            for(int i=0;i<4;i++){
                int nRow=row+deltaRow[i];
                int nCol=col+deltaCol[i];
                if(nRow>=0 && nRow<rows && nCol>=0 && nCol<cols && grid[nRow][nCol]==1 && visited[nRow][nCol]==0){
                    q.add(new Pair(nRow,nCol));
                    visited[nRow][nCol]=1;
                }
            }
        }
        int count=0;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j]==1 && visited[i][j]==0){
                    count++;
                }
            }
        }
        return count;
    }
}