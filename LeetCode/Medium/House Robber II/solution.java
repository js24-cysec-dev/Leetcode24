class Solution {
    int maxrob(int nums[], int s, int e) {
        if (e < s)
            return 0;
        if (e == s)
            return nums[s];
        int dp[] = new int[e + 2];
        dp[s] = 0;
        dp[s + 1] = nums[s];
        for (int i = s + 2; i <= e + 1; i++) {
            dp[i] = Math.max(nums[i - 1] + dp[i - 2], dp[i - 1]);
        }
        return dp[e + 1];

    }

    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return nums[0];
        return Math.max(maxrob(nums, 0, n - 2), maxrob(nums, 1, n - 1));
    }
}