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
        // int n = nums.length;
        // int totalSum = nums[0];

        // int maxKadaneSum = nums[0];
        // int maxCurrSum = nums[0];

        // int minKadaneSum = nums[0];
        // int minCurrSum = nums[0];

        // for(int i=1 ; i<n ; i++){
        //     totalSum += nums[i];

        //     maxCurrSum = Math.max(maxCurrSum+nums[i], nums[i]);
        //     maxKadaneSum = Math.max(maxKadaneSum, maxCurrSum);

        //     minCurrSum = Math.min(minCurrSum+nums[i], nums[i]);
        //     minKadaneSum = Math.min(minKadaneSum, minCurrSum);
        // }

        // // If all elements are negative
        // if(maxKadaneSum < 0){
        //     return maxKadaneSum; 
        // }
        
        // int maxCircularSum = totalSum - minKadaneSum;
        // return Math.max(maxKadaneSum, maxCircularSum);


        int n = nums.length;
        int result = nums[0];
        for(int i=0 ; i<n ; i++){
            int currSum = 0;
            for(int j=i ; j<i+n ; j++){
                int index = j % n;
                currSum += nums[index];
                result = Math.max(result, currSum);
            }
        }
        return result;



        // int n = nums.length;
        // int result = nums[0];
        // for(int i=0 ; i<n ; i++){
        //     int maxSum = getMaxSum(i, nums);
        //     result = Math.max(result, maxSum);
        // }
        // return result;
    }
}