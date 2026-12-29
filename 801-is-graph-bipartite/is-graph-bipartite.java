class Solution {
    boolean dfs(int[][]graph,int node,int c,int[] color){
        color[node]=c;
        for(int nbr:graph[node]){
            if(color[nbr]==-1){
                if(!dfs(graph,nbr,1-c,color)){
                    return false;
                }
            }
                else if(color[nbr]==c){
                    return false;
                }
            
        }
        return true;
    }
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        int[] color=new int[n];
        Arrays.fill(color,-1);

        for(int i=0;i<n;i++){
            if(color[i]==-1 && !dfs(graph,i,0,color)){
                return false;
            }
        }
        return true;
    }
}