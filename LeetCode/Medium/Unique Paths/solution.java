class Solution {
    int path(int m,int n,int memo[][]){
        if(m==0||n==0)return 0;
        if(m==1||n==1)return 1;
        if(memo[m][n]!=-1) return memo[m][n];
        return memo[m][n]=path(m-1,n,memo)+path(m,n-1,memo);

    }
    
    public int uniquePaths(int m, int n) {
       
        int memo[][] = new int [m+1][n+1];
        for(int []r:memo){
            Arrays.fill(r,-1);
        }
        return path(m,n,memo);
    }
}