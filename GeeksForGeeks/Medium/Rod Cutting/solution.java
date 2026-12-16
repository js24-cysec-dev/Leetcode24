class Solution {
    int B(int n,int[] price,int memo[]){
        if(n==0)return 0;
        if(memo[n] != -1) return memo[n];        int mx=0;
        for(int i=1;i<=n;i++){
            mx=Math.max(mx,price[i-1]+B(n-i,price,memo));
        }
        return memo[n]=mx;
    }
    
    public int cutRod(int[] price) {
        int n = price.length;
        int memo[] = new int[n+1];
        Arrays.fill(memo,-1);
        return B(n,price,memo);
        
    }
}