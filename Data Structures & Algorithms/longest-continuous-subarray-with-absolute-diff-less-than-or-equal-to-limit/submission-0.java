class Solution {
    public int longestSubarray(int[] nums, int limit) {
        int n = nums.length;
        int result = 0;
        for(int i=0 ; i<n ; i++){
            int min = nums[i];
            int max = nums[i];
            for(int j=i ; j<n ; j++){
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                if(max-min > limit) break;
                result = Math.max(result, j-i+1);
            }
        }
        return result;
    }
}