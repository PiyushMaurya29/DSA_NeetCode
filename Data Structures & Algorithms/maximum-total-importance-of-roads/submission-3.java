class Solution {
    public long maximumImportance(int n, int[][] roads) {

        int[] inDegree = new int[n];
        for(int[] r : roads){
            int u = r[0];
            int v = r[1];
            inDegree[u]++;
            inDegree[v]++;
        }

        Arrays.sort(inDegree);

        long result = 0;
        // for(int i=0 ; i<n ; i++){
        //     result += (inDegree[i] * (long)(i+1));
        // }
        for(int i=n-1 ; i>=0 ; i--){
            result += ((long)inDegree[i] * (n--));
        }
        return result;
    }
}
