class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int c = 1, i = 0;
        for (int j = 1; j < n; j++) {
            if (intervals[j][0] >= intervals[i][1]) {
                c++;
                i = j;
            }
        }
        return n - c;
    }
}
