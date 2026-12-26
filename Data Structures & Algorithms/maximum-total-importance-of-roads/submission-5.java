class Solution {
    public long maximumImportance(int n, int[][] roads) {

        int[] degree = new int[n];
        for(int[] r : roads){
            int u = r[0];
            int v = r[1];
            degree[u]++;
            degree[v]++;
        }

        Arrays.sort(degree);

        long result = 0;
        for(int i=0 ; i<n ; i++){
            result += (degree[i] * (long)(i+1));
        }
        // for(int i=n-1 ; i>=0 ; i--){
        //     result += ((long)degree[i] * (n--));
        // }
        return result;
    }
}
