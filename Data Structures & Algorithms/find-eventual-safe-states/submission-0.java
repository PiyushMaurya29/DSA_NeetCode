class Solution {
    public int[] eventualSafeNodes(int[][] graph) {
        // We need to think in reverse moving from safe nodes to other nodes

        int n = graph.length;
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0 ; i<n ; i++){
            adjList.add(new ArrayList<>());
        }

        int[] inDegree = new int[n];
        for(int i=0 ; i<n ; i++){
            int u = i;
            for(int v : graph[i]){
                adjList.get(v).add(u);
                inDegree[u]++;
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for(int i=0 ; i<n ; i++){
            if(inDegree[i] == 0){
                queue.offer(i);
            }
        }
        List<Integer> list = new ArrayList<>();
        while(!queue.isEmpty()){
            int curr = queue.poll();
            list.add(curr);

            for(int adjNode : adjList.get(curr)){
                inDegree[adjNode]--;
                if(inDegree[adjNode] == 0){
                    queue.offer(adjNode);
                }
            }
        }
        
        int[] result = new int[list.size()];
        for(int i=0 ; i<list.size() ; i++){
            result[i] = list.get(i);
        }
        Arrays.sort(result);
        return result;

    }
}
