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


    int[] parent, size, rank;
    public int find(int x){
        if(x == parent[x]){
            return x;
        }
        return parent[x] = find(parent[x]);
    }
    public void unionBySize(int u, int v){
        int pu = find(u);
        int pv = find(v);
        if(pu == pv) return;

        if(size[pu] > size[pv]){
            parent[pv] = pu;
            size[pu] += size[pv];
        }
        else{
            parent[pu] = pv;
            size[pv] += size[pu];
        }
    }
    public void unionByRank(int u, int v){
        int pu = find(u);
        int pv = find(v);

        if(pu == pv) return;

        if(rank[pu] > rank[pv]){
            parent[pv] = pu;
        }
        else if(rank[pv] > rank[pu]){
            parent[pu] = pv;
        }
        else{
            parent[pv] = pu;
            rank[pu]++;
        }
    }
    public int minScore(int n, int[][] roads) {
        parent = new int[n];
        size = new int[n];
        rank = new int[n];

        for(int i=0 ; i<n ; i++){
            parent[i] = i;
            size[i] = 1;
            rank[i] = 0;
        }
        for(int[] r : roads){
            int u = r[0]-1;
            int v = r[1]-1;
            // unionBySize(u, v);
            unionByRank(u, v);
        }
        int parent = find(0);

        int result = Integer.MAX_VALUE;
        for(int[] r : roads){
            int u = r[0]-1;
            int v = r[1]-1;
            int w = r[2];
            
            if(find(u) == parent){
                result = Math.min(result, w);
            }
        }
        return result;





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
        // return solveBFS(adjList);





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
