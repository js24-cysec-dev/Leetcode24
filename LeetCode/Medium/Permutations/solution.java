class Solution {
    List<List<Integer>> res = new ArrayList<List<Integer>>();

    void dfs(int nums[], int i) {
        if (i == nums.length) {
            List<Integer> t = new ArrayList<>();
            for (int x : nums) t.add(x);
            res.add(t);
            return;
        }
        for (int j = i; j < nums.length; j++) {
            int temp = nums[i]; nums[i] = nums[j]; nums[j] = temp;
            dfs(nums, i + 1);
            temp = nums[i]; nums[i] = nums[j]; nums[j] = temp;
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        dfs(nums, 0);
        return res;
    }
}