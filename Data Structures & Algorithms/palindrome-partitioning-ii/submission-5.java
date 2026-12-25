class Solution {
    public boolean isPalindrome(int i, int j, String s){
        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }


    Boolean[][] dpPalindrome;
    public boolean isPalindrome2(int i, int j, String s){
        if(i >= j) return dpPalindrome[i][j] = true;
        if(dpPalindrome[i][j] != null){
            return dpPalindrome[i][j];
        }
        if(s.charAt(i) == s.charAt(j)){
            return dpPalindrome[i][j] = isPalindrome2(i+1, j-1, s);
        }
        else return dpPalindrome[i][j] = false;
    }

    Integer[] dp;
    public int solve(int index, String s){
        if(index >= s.length()) return 0;

        if(dp[index] != null){
            return dp[index];
        }

        int result = Integer.MAX_VALUE;
        for(int i=index ; i<s.length() ; i++){
            if(isPalindrome2(index, i, s)){
                int cuts = 1 + solve(i+1, s);
                result = Math.min(result, cuts);
            }
        }
        return dp[index] = result;
    }
    public int minCut(String s) {
        int n = s.length();
        dp = new Integer[n+1];
        dpPalindrome = new Boolean[n+1][n+1];
        return solve(0, s)-1;
    }
}
