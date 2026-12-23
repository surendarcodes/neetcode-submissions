class Solution {
    public int maxArea(int[] heights) {
        int result = 0;
        int n = heights.length;
        int left = 0, right = n-1;
        while (left <= right) {
            int currArea = Math.min(heights[left], heights[right]) * (right - left);
            result = Math.max(result, currArea);
            if (heights[left] < heights[right])
                left++;
            else 
                right--;
        }
        return result;
    }
}
