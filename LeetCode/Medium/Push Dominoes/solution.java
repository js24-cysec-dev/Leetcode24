class Solution {
    public String pushDominoes(String dominoes) {
        int l=0,n=dominoes.length();
        StringBuilder sb = new StringBuilder(dominoes);
        for(int r=0;r<n;r++){
            if(sb.charAt(r)=='.')continue;
            else if(sb.charAt(l)==sb.charAt(r)||sb.charAt(l)=='.' && sb.charAt(r)=='L'){
                for(int i=l;i<r;i++){
                    sb.setCharAt(i,sb.charAt(r));
                }
            }
            else if(sb.charAt(l)=='R' && sb.charAt(r)=='L'){
                int d=(r-l-1)/2;
                for(int i=1;i<=d;i++){
                    sb.setCharAt(l+i,'R');
                    sb.setCharAt(r-i,'L');
                }
            }
            l=r;
        }
        if(sb.charAt(l)=='R'){for(int i=l+1;i<n;i++)sb.setCharAt(i,'R');}
        return sb.toString();
    }
}