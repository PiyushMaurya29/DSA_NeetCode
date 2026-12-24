class Solution {
    public void solveDFS(int node, boolean[] visited, List<List<int[]>> adjList, int[] result){
        visited[node] = true;
        for(int[] adj : adjList.get(node)){
            int adjNode = adj[0];
            int adjDistance = adj[1];
            result[0] = Math.min(result[0], adjDistance);
            
            if(!visited[adjNode]){
                solveDFS(adjNode, visited, adjList, result);
            }
        }
    }

    public int solveBFS(List<List<int[]>> adjList){
        int n = adjList.size();
        boolean[] visited = new boolean[n];

        int result = Integer.MAX_VALUE;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(0);
        visited[0] = true;

        while(!queue.isEmpty()){
            int curr = queue.poll();
            for(int[] adj : adjList.get(curr)){
                int adjNode = adj[0];
                int adjDistance = adj[1];

                result = Math.min(result, adjDistance);

                if(!visited[adjNode]){
                    visited[adjNode] = true;
                    queue.offer(adjNode);
                }
            }
        }
        return result;
    }
    public int minScore(int n, int[][] roads) {
        List<List<int[]>> adjList = new ArrayList<>();
        for(int i=0 ; i<n ; i++){
            adjList.add(new ArrayList<>());
        }
        for(int[] r : roads){
            int u = r[0]-1;
            int v = r[1]-1;
            int w = r[2];
            adjList.get(u).add(new int[]{v, w});
            adjList.get(v).add(new int[]{u, w});
        }
        return solveBFS(adjList);
        


        // List<List<int[]>> adjList = new ArrayList<>();
        // for(int i=0 ; i<n ; i++){
        //     adjList.add(new ArrayList<>());
        // }
        // for(int[] r : roads){
        //     int u = r[0]-1;
        //     int v = r[1]-1;
        //     int w = r[2];
        //     adjList.get(u).add(new int[]{v, w});
        //     adjList.get(v).add(new int[]{u, w});
        // }

        // boolean[] visited = new boolean[n];
        // int[] result = {Integer.MAX_VALUE};
        // solveDFS(0, visited, adjList, result);
        // return result[0];
    }
}
