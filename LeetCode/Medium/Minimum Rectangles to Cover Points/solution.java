class Solution {
    public int minRectanglesToCoverPoints(int[][] points, int w) {
        int n = points.length;
        Arrays.sort(points, (a, b) -> Integer.compare(a[0], b[0]));
        int c = 1, s = points[0][0];
        for (int j = 1; j < n; j++) {
            if (points[j][0] > s + w) {
                c++;
                s = points[j][0];
            }
        }
        return c;
    }
}
