class Solution {
    int MED(String s1,String s2,int n,int m,int memo[][]){
        if(n==0)return m;
        if(m==0) return n;
        if(memo[n][m]!=-1)return memo[n][m];
        if(s1.charAt(n-1)==s2.charAt(m-1)){
            return memo[n][m]=MED(s1,s2,n-1,m-1,memo);
        }
        return memo[n][m]=1+Math.min(MED(s1,s2,n-1,m-1,memo),Math.min(MED(s1,s2,n-1,m,memo),MED(s1,s2,n,m-1,memo)));
    }
    
    
    
    
    public int minDistance(String word1, String word2) {
        int n=word1.length(),m=word2.length();
        int memo[][] = new int[n+1][m+1];
        for(int r[]:memo){
            Arrays.fill(r,-1);
        }
        return MED(word1,word2,n,m,memo);
    }
}