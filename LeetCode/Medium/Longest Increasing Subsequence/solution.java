class Solution {
    int LIS(int nums[],int i,int[] memo){
        int mx=1;
        if(memo[i]!=-1)return memo[i];
        for(int j=0;j<i;j++){
            if(nums[j]<nums[i]){
                mx=Math.max(mx,1+LIS(nums,j,memo));
            }
        }
        return memo[i]=mx;
    }
    public int lengthOfLIS(int[] nums) {
        int n=nums.length,mx=0;
        int memo[] = new int[n+1];
        Arrays.fill(memo,-1);
        for(int i=0;i<n;i++){
            mx=Math.max(mx,LIS(nums,i,memo));
        }
        return mx;
    }
}