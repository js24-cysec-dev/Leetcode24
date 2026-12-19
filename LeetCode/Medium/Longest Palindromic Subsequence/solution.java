class Solution {
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        Integer[][] memo = new Integer[n][n];
        return sub(s, 0, n - 1, memo);
    }

    int sub(String s, int i, int j, Integer[][] memo) {
        if (i > j) {
            return 0;
        }
        if (i == j) {
            return 1;
        }
        if (memo[i][j] != null) {
            return memo[i][j];
        }

        int result;
        if (s.charAt(i) == s.charAt(j)) {
            result = 2 + sub(s, i + 1, j - 1, memo);
        } else {
            result = Math.max(sub(s, i + 1, j, memo), sub(s, i, j - 1, memo));
        }
        
        memo[i][j] = result;
        return result;
    }
}