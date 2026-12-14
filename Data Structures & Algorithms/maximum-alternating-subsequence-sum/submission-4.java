class Solution {
    public long getAlternatingSum(List<Integer> list){
        long sum = 0;
        for(int i=0 ; i<list.size() ; i++){
            // if(i%2 == 0){
            //     sum += list.get(i);
            // }
            // else{
            //     sum -= list.get(i);
            // }

            sum += (i%2 == 0) ? list.get(i) : -list.get(i);
        }
        return sum;
    }
    public long solve(int index, List<Integer> list, int[] nums){
        if(index >= nums.length){
            return getAlternatingSum(list);
        }

        list.add(nums[index]);
        long take = solve(index+1, list, nums);
        list.remove(list.size()-1);
        long notTake = solve(index+1, list, nums);

        return Math.max(take, notTake);
    }

    Long[][] dp;
    public long solve(int prevSign, int index, int[] nums){
        if(index >= nums.length) return 0;
        if(dp[prevSign+1][index] != null){
            return dp[prevSign+1][index];
        }

        long take = 0;
        if(prevSign == -1){
            take = nums[index] + solve(-prevSign, index+1, nums);
        }
        else take = -nums[index] + solve(-prevSign, index+1, nums);

        long notTake = solve(prevSign, index+1, nums);

        return dp[prevSign+1][index] = Math.max(take, notTake);
    }
    public long maxAlternatingSum(int[] nums) {
        long plus = 0;
        long minus = 0;
        for (int num : nums) {

            long newPlus = Math.max(plus, minus + num);

            long newMinus = Math.max(minus, plus - num);

            plus = newPlus;
            minus = newMinus;
        }
        return plus;


        // dp = new Long[3][nums.length+1];
        // return solve(-1, 0, nums);


        // return solve(0, new ArrayList<>(), nums);
    }
}
