class Solution {
    public boolean dfs(int node, int currColor, int[] color, int[][] graph){
        color[node] = currColor;
        for(int adjNode : graph[node]){
            if(color[adjNode] == -1){
                if(!dfs(adjNode, 1-currColor, color, graph)){
                    return false;
                }
            }
            // If adjacent node is already colored and having the same color as current node return false
            else if(color[adjNode] == color[node]){
                return false;
            }
        }
        return true;
    }
    public boolean bfs(int node, int[] color, int[][] graph){
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{node, 0});
        color[node] = 0;

        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            int currNode = curr[0];
            int currColor = curr[1];

            for(int adjNode : graph[currNode]){
                if(color[adjNode] == -1){
                    color[adjNode] = 1-currColor;
                    queue.offer(new int[]{adjNode, 1-currColor});
                }
                // If adjacent node is already colored and having the same color as current node return false
                else if(color[adjNode] == color[currNode]){
                    return false;
                }
            }
        }
        return true;
    }

    public boolean bfs2(int node, int[] color, int[][] graph){
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(node);
        color[node] = 0;

        while(!queue.isEmpty()){
            int currNode = queue.poll();
            for(int adjNode : graph[currNode]){
                if(color[adjNode] == -1){
                    color[adjNode] = 1-color[currNode];
                    queue.offer(adjNode);
                }
                // If adjacent node is already colored and having the same color as current node return false
                else if(color[adjNode] == color[currNode]){
                    return false;
                }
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
                // if(!dfs(i, 0, color, graph)){
                //     return false;
                // }
                if(!bfs(i, color, graph)){
                    return false;
                }
                // if(!bfs2(i, color, graph)){
                //     return false;
                // }
            }
        }
        return true;
    }
}
