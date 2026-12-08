class Solution {
    public int maxArea(int[] height) {
        
        int left = 0, right = height.length - 1;

        int maximumArea = 0;
        while(left <= right) {
            int currArea = (right - left) * Math.min(height[left], height[right]);
            maximumArea = Math.max(maximumArea, currArea);
            if(height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        
        return maximumArea;
    }
}