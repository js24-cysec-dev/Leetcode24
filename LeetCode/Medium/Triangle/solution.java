class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n=triangle.size();

        int dp[][] = new int[n][];

        //separate allocation of columns
        for(int i=0;i<n;i++){
            dp[i]=new int[i+1];
        }
         
        int s=0;
        for(int i=0;i<n;i++){
            dp[i][0] = s+triangle.get(i).get(0);
            s=dp[i][0];
        }

        s=0;
        for(int i=0;i<n;i++){
            dp[i][i] = s+triangle.get(i).get(i);
            s=dp[i][i];
        }

        for(int i=2;i<n;i++){
            for(int j=1;j<i;j++){
                dp[i][j] = Math.min(dp[i-1][j],dp[i-1][j-1])+triangle.get(i).get(j);
            }
        }

        return Arrays.stream(dp[n-1]).min().getAsInt();

    }
}