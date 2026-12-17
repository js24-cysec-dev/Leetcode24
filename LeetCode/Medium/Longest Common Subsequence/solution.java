class Solution {
    int LCS(String s1,String s2,int n,int m,int[][] memo ){
        if(n==0||m==0)return 0;
        if(memo[n][m]!=-1)return memo[n][m];int mx=0;
        if(s1.charAt(n-1)==s2.charAt(m-1)){
            mx = 1+LCS(s1,s2,n-1,m-1,memo);
            return memo[n][m]=mx;
        }
        return memo[n][m]=Math.max(LCS(s1,s2,n-1,m,memo),LCS(s1,s2,n,m-1,memo));
    }
    
    
    
    public int longestCommonSubsequence(String text1, String text2) {
        int n=text1.length(),m=text2.length();
        int memo[][] = new int[n+1][m+1];
        for(int r[]:memo){
            Arrays.fill(r,-1);
        }
        return LCS(text1,text2,n,m,memo);
    }
}