package org.audioengineer.leetcode.p0001twosum.s2;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/// 1. Two Sum.
///
/// [Description](https://leetcode.com/problems/two-sum/description/)
class Solution {
    public int[] twoSum(int[] nums, int target) {
        final Map<Integer, Integer> diffs = new ConcurrentHashMap<>();

        for (int i = 0; i < nums.length; i++) {
            final int num = nums[i];
            final int diff = target - num;

            if (diffs.containsKey(diff)) {
                return new int[] {diffs.get(diff), i};
            }

            diffs.put(num, i);
        }

        return new int[] {};
    }
}
