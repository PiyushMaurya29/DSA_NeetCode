class Solution {
    public int getMaxSum(int startIndex, int[] nums){
        int n = nums.length;
        int maxSum = nums[startIndex];
        int currSum = nums[startIndex];

        // Using Kadanes Algorithm
        for(int i=startIndex+1 ; i<startIndex+n ; i++){
            int currIndex = i % n;
            currSum = Math.max(currSum+nums[currIndex], nums[currIndex]);
            maxSum = Math.max(maxSum, currSum);
        }
        return maxSum;
    }
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        int result = nums[0];
        for(int i=0 ; i<n ; i++){
            int maxSum = getMaxSum(i, nums);
            result = Math.max(result, maxSum);
        }
        return result;
    }
}