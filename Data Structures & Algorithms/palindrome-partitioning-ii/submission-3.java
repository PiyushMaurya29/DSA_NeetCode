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


    
    public boolean isPalindrome2(int i, int j, String s){
        if(i >= j) return true;
        if(s.charAt(i) == s.charAt(j)){
            return isPalindrome2(i+1, j-1, s);
        }
        else return false;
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
        dp = new Integer[s.length()+1];
        return solve(0, s)-1;
    }
}
