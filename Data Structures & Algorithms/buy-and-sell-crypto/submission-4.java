class Solution {
    Integer[][][] dp;
    public int solve(int index, int canBuy, int transactionCount, int[] prices){
        if(transactionCount == 1) return 0;
        if(index >= prices.length) return 0;

        if(dp[index][canBuy][transactionCount] != null){
            return dp[index][canBuy][transactionCount];
        }

        if(canBuy == 1){
            int buy = -prices[index] + solve(index+1, 0, transactionCount, prices);
            int notBuy = solve(index+1, 1, transactionCount, prices);
            return dp[index][canBuy][transactionCount] = Math.max(buy, notBuy);
        }
        else{
            int sell = prices[index] + solve(index+1, 1, transactionCount+1, prices);
            int notSell = solve(index+1, 0, transactionCount, prices);
            return dp[index][canBuy][transactionCount] = Math.max(sell, notSell);
        }
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int minPrice = Integer.MAX_VALUE;
        int result = 0;
        for(int p : prices){
            minPrice = Math.min(minPrice, p);
            int maxProfit = p - minPrice;
            result = Math.max(result, maxProfit);
        }
        return result;
        


        // int n = prices.length;
        // int result = 0;
        // for(int i=0 ; i<n ; i++){
        //     for(int j=i+1 ; j<n ; j++){
        //         int profit = prices[j]-prices[i];
        //         result = Math.max(result, profit);
        //     }
        // }
        // return result;



        // dp = new Integer[prices.length+1][2][2];
        // return solve(0, 1, 0, prices);
    }
}
