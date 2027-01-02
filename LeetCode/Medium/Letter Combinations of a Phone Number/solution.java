class Solution {
    List<String> res=new ArrayList<String>();
    String[] keypad={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    void dfs(String digits,int i,String t){
        if(i==digits.length()){res.add(t);return;}
        int d=digits.charAt(i)-'0';
        for(char c:keypad[d].toCharArray()){
            dfs(digits,i+1,t+c);
        }
    }
    public List<String> letterCombinations(String digits) {
        dfs(digits,0,"");
        return res;
    }
}
