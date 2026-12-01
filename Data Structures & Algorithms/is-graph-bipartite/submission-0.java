class Solution {
    public boolean dfs(int node, int currColor, int[] color, int[][] graph){
        color[node] = currColor;
        for(int adjNode : graph[node]){
            if(color[adjNode] == -1){
                if(!dfs(adjNode, 1-currColor, color, graph)){
                    return false;
                }
            }
            else if(color[adjNode] == color[node]){
                return false;
            }
        }
        return true;
    }
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for(int i=0 ; i<n ; i++){
            if(color[i] == -1){
                if(!dfs(i, 0, color, graph)){
                    return false;
                }
            }
        }
        return true;
    }
}
