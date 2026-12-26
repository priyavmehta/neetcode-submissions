class Solution {
    public int maxArea(int[] heights) {
        int area = 0, start = 0, end = heights.length - 1;

        while (end > start) {
            area = Math.max(area, (end - start) * Math.min(
                heights[start], heights[end]
            ));

            if (heights[start] > heights[end]) end--;
            else start++;
        }

        return area;
    }
}
