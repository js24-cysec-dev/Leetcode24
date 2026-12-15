class Solution {
    int mc(int amt,int coins[],int memo[]){
        if(amt==0)return 0;
        if(memo[amt]!=-1)return memo[amt];
        int mn=1000000;
        for(int i=0;i<coins.length;i++){
            if(coins[i]<=amt){
                mn=Math.min(mn,1+mc(amt-coins[i],coins,memo));
            }
        }
        return memo[amt]=mn;
    }
    
    
    
    public int coinChange(int[] coins, int amount) {
        int memo[]=new int[amount+1];
        Arrays.fill(memo,-1);
        int x=mc(amount,coins,memo);
        return x==1000000?-1:x;
    }
}