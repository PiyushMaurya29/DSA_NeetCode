class Solution {

    public boolean isPossible(String prev, String curr){
        if(prev.length()+1 != curr.length()){
            return false;
        }
        int i=0, j=0;
        while(i<prev.length() && j<curr.length()){
            if(prev.charAt(i) == curr.charAt(j)){
                i++;
                // j++;
            }
            // else j++;
            j++;
        }
        return i == prev.length();
    }
    public boolean isPossible2(String prev, String curr){
        if(prev.length()+1 != curr.length()){
            return false;
        }
        int i = 0;
        for(int j=0 ; j<curr.length() ; j++){
            if(prev.charAt(i) == curr.charAt(j)){
                i++;
                if(i == prev.length()){
                    return true;
                }
            }
        }   
        return i == prev.length();
    }


    Integer[][] dp;
    public int solve(int prevIndex, int currIndex, String[] words){
        if(currIndex >= words.length){
            return 0;
        }

        if(dp[prevIndex+1][currIndex] != null){
            return dp[prevIndex+1][currIndex];
        }

        int take = 0;
        if(prevIndex==-1 || isPossible2(words[prevIndex], words[currIndex])){
            take = 1 + solve(currIndex, currIndex+1, words);
        }
        int notTake = solve(prevIndex, currIndex+1, words);
        return dp[prevIndex+1][currIndex] = Math.max(take, notTake);
    }
    public int longestStrChain(String[] words) {
        Arrays.sort(words, (a,b) -> Integer.compare(a.length(), b.length()));
        Map<String, Integer> map = new HashMap<>();
        int result = 0;
        for(String w : words){
            int currMax = 1;
            for(int i=0 ; i<w.length() ; i++){
                String str = w.substring(0, i) + w.substring(i+1, w.length());
                if(map.containsKey(str)){
                    currMax = Math.max(currMax, 1+map.get(str));
                }
            }
            
            map.put(w, currMax);
            result = Math.max(result, currMax);
        }
        return result;



        // int n = words.length;
        // Arrays.sort(words, (a,b) -> Integer.compare(a.length(), b.length()));

        // int[] dp = new int[n];
        // Arrays.fill(dp, 1);

        // int result = 0;
        // for(int i=0 ; i<n ; i++){
        //     for(int j=0 ; j<i ; j++){
        //         if(isPossible(words[j], words[i])){
        //             dp[i] = Math.max(dp[i], 1+dp[j]);
        //         }
        //     }
        //     result = Math.max(result, dp[i]);
        // }
        // return result;



        // int n = words.length;
        // Arrays.sort(words, (a,b) -> Integer.compare(a.length(), b.length()));
        // dp = new Integer[n+1][n+1];
        // return solve(-1, 0, words);
    }
}
