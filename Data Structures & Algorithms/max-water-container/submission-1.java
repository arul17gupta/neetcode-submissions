class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int i = 0, j = n - 1;
        int ans = 0;
        while (j > i) {
            int vol = 0;
            int height = Math.min(heights[j], heights[i]);
            vol = height *( j - i);
            ans = Math.max(ans, vol);
            if (heights[j] >= heights[i]) {
                i++;
            } else {
                j--;
            }
        }
        return ans;
    }
}
