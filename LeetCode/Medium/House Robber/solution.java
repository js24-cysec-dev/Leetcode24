class Solution {
    int maxrob(int n, int[] p,int memo[]) {
        if (n == 0)
            return 0;
        if (n == 1)
            return memo[n]=p[0];
        if (memo[n] != -1)
            return memo[n];

        return memo[n]=Math.max(p[n - 1] + maxrob(n - 2, p,memo), maxrob(n - 1, p,memo));
    }

    public int rob(int[] nums) {
        int n = nums.length;
        int memo[] = new int[n + 1];
        Arrays.fill(memo, -1);
        return maxrob(n, nums,memo);
    }
}