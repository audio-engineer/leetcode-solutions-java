package org.audioengineer.leetcode.containerwithmostwater;

/// 11. Container With Most Water.
///
/// [Description](https://leetcode.com/problems/container-with-most-water/description/)
class Solution {
    public int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;

        while (left < right) {
            final int maxHeight = Math.min(height[left], height[right]);

            maxArea = Math.max(maxArea, (right - left) * maxHeight);

            if (height[left] < height[right]) {
                left++;

                continue;
            }

            right--;
        }

        return maxArea;
    }
}
