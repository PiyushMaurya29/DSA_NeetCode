class Solution {
    Integer[][][] dp;
    public int solve(int left, int right, int points, int k, int[] cardPoints){
        if(k == 0){
            return points;
        }
        if(dp[left][right][k] != null){
            return dp[left][right][k];
        }
        int takeLeft = solve(left+1, right, points+cardPoints[left], k-1, cardPoints);
        int takeRight = solve(left, right-1, points+cardPoints[right], k-1, cardPoints);
        return dp[left][right][k] = Math.max(takeLeft, takeRight);
    }
    public int maxScore(int[] cardPoints, int k) {
        // int n = cardPoints.length;
        // if(n <= k){
        //     int sum = 0;
        //     for(int point : cardPoints){
        //         sum += point;
        //     }
        //     return sum;
        // }
        // dp = new Integer[n+1][n+1][k+1];
        // return solve(0, n-1, 0, k, cardPoints);


        // List<Integer> list = new ArrayList<>();
        // for(int c : cardPoints){
        //     list.add(c);
        // }
        // for(int c : cardPoints){
        //     list.add(c);
        // }
        // int result = 0;
        // int sum = 0;
        // int left = 0;
        // for(int right=0 ; right<list.size() ; right++){
        //     sum += list.get(right);
        //     if(right-left+1 > k){
        //         sum -= list.get(left);
        //         left++;
        //     }
        //     result = Math.max(result, sum);
        // }
        // return result;


        int n = cardPoints.length;
        int totalSum = 0;
        for(int c : cardPoints){
            totalSum += c;
        }
        if(n <= k){
            return totalSum;
        }
        int windowSize = n-k;
        int minSum = Integer.MAX_VALUE;
        int currSum = 0;
        int left=0, right=0;
        while(right < n){
            currSum += cardPoints[right];
            if(right-left+1 > windowSize){
                currSum -= cardPoints[left];
                left++;
            }
            if(right-left+1 == windowSize){
                minSum = Math.min(minSum, currSum);
            }
            right++;
        }
        return (totalSum - minSum);
    }
}