class Pair{
    int row;
    int col;
    int step;
    Pair(int row,int col,int step){
        this.row=row;
        this.col=col;
        this.step=step;
    }
}
class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m=mat.length;
        int n=mat[0].length;
        int dist[][]=new int[m][n];
        int [][] visited=new int[m][n];
        Queue<Pair>q=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==0){
                    q.add(new Pair(i,j,0));
                    visited[i][j]=1;
                }
                else{
                    visited[i][j]=0;
                }
            }
        }
        int[] deltaR={-1,0,1,0};
        int[] deltaC={0,1,0,-1};
        while(!q.isEmpty()){
            int r=q.peek().row;
            int c=q.peek().col;
            int s=q.peek().step;
            q.remove();
            dist[r][c]=s;
            for(int i=0;i<4;i++){
                int nRow=r+deltaR[i];
                int nCol=c+deltaC[i];
                if(nRow>=0 && nCol>=0 && nRow<m && nCol<n && 
                visited[nRow][nCol]==0 ){
                    visited[nRow][nCol]=1;
                    q.add(new Pair(nRow,nCol,s+1));
                }
            }
        } 
        return dist;
    }
}