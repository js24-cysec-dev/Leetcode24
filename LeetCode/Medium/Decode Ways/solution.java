class Solution {
    public int numDecodings(String s) {
        int n=s.length();
        if(n==0||s.charAt(0)=='0')return 0;
        int dp[] = new int[n+1];
        dp[0]=dp[1]=1;
        for(int i=2;i<=n;i++){
            char c = s.charAt(i-1),d=s.charAt(i-2);
            if(c>'0')dp[i]=dp[i-1];
            if(d=='1'||(d=='2' && c<='6'))dp[i]+=dp[i-2];
        }
        return dp[n];

    }
}