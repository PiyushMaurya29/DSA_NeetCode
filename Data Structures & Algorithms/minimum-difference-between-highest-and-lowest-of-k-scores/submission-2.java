class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int result = Integer.MAX_VALUE;
        for(int i=0 ; i<=nums.length-k ; i++){
            int diff = nums[i+k-1]-nums[i];
            result = Math.min(result, diff);
        }
        return result;



        // Arrays.sort(nums);
        // int result = Integer.MAX_VALUE;
        // int left=0, right=k-1;
        // while(right < nums.length){
        //     int diff = nums[right]-nums[left];
        //     result = Math.min(result, diff);

        //     left++;
        //     right++;
        // }
        // return result;

    }
}