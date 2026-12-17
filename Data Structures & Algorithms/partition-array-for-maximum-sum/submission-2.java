class Solution {
    public int getMax(int i, int j, int[] arr){
        int max = arr[i];
        for(int k=i ; k<=j ; k++){
            max = Math.max(max, arr[k]);
        }
        return max;
    }

    Integer[] dp;
    public int solve(int index, int[] arr, int k){
        if(index >= arr.length) return 0;

        if(dp[index] != null){
            return dp[index];
        }

        int result = 0;
        int max = arr[index];
        for(int i=index ; i<Math.min(index+k, arr.length) ; i++){
            // int max = getMax(index, i, arr);
            max = Math.max(max, arr[i]);
            int length = i-index+1;

            int currSum = (max*length) + solve(i+1, arr, k);
            result = Math.max(result, currSum);
        }
        return dp[index] = result;
    }
    public int maxSumAfterPartitioning(int[] arr, int k) {
        dp = new Integer[arr.length+1];
        return solve(0, arr, k);
    }
}
