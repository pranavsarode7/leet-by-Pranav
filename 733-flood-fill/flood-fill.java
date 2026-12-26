class Solution {
    void dfs(int[][]image,int row,int col,int color,int oldColor){
        int m=image.length;
        int n=image[0].length;
        if(row<0 || row>=m || col<0 || col>=n || image[row][col]!=oldColor){
            return;
        }
        
        image[row][col]=color;
        dfs(image,row-1,col,color,oldColor);
        dfs(image,row,col+1,color,oldColor);
        dfs(image,row+1,col,color,oldColor);
        dfs(image,row,col-1,color,oldColor);

    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc]==color){
            return image;
        }
        int oldColor=image[sr][sc];
        dfs(image,sr,sc,color,oldColor);
        return image;
    }
}