class Solution {
    List<String> res = new ArrayList<String>();
    void dfs(int n, int i, int j, String s) {
        if (s.length() == 2 * n) {
            res.add(s);
            return;
        }
        if (i < n) dfs(n, i + 1, j, s + '(');
        if (j < i) dfs(n, i, j + 1, s + ')');
    }
    public List<String> generateParenthesis(int n) {
        dfs(n, 0, 0, "");
        return res;
    }
}
