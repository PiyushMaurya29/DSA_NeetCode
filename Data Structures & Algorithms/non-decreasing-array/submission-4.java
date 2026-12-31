class Solution {
    Integer[][] dp;
    public int solveLIS(int prevIndex, int currIndex, int[] nums){
        if(currIndex >= nums.length) return 0;

        if(dp[prevIndex+1][currIndex] != null){
            return dp[prevIndex+1][currIndex];
        }

        int take = 0;
        if(prevIndex == -1 || nums[currIndex]>=nums[prevIndex]){
            take = 1 + solveLIS(currIndex, currIndex+1, nums);
        }
        int notTake = solveLIS(prevIndex, currIndex+1, nums);

        return dp[prevIndex+1][currIndex] = Math.max(take, notTake);
    }
    public boolean checkPossibility(int[] nums) {
        // int n = nums.length;
        // int[] dp = new int[n];
        // Arrays.fill(dp, 1);
        // int lis = 0;
        // for(int i=1 ; i<n ; i++){
        //     for(int j=0 ; j<i ; j++){
        //         if(nums[i] >= nums[j]){
        //             dp[i] = Math.max(dp[i], 1+dp[j]);
        //         }
        //     }
        //     lis = Math.max(lis, dp[i]);
        // }
        // return (lis==n-1 || lis==n);


        // int n = nums.length;
        // dp = new Integer[n+1][n+1];
        // int lis = solveLIS(-1, 0, nums);
        // return (lis==n-1 || lis==n);



        int count = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                count++;

                if (count > 1) {
                    return false;
                }
                // Modify nums[i] if possible
                if (i == 0 || nums[i - 1] <= nums[i + 1]) {
                    nums[i] = nums[i + 1];
                }
                // Otherwise modify nums[i + 1]
                else {
                    nums[i + 1] = nums[i];
                }
            }
        }
        return true;
    }
}