package org.audioengineer.leetcode.p0001twosum.s2;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/// 1. Two Sum.
///
/// [Description](https://leetcode.com/problems/two-sum/description/)
class SolutionTest {
    private static Stream<Object[]> provideTestCases() {
        return Stream.of(
                new Object[] {new int[] {2, 7, 11, 15}, 9, new int[] {0, 1}},
                new Object[] {new int[] {3, 2, 4}, 6, new int[] {1, 2}},
                new Object[] {new int[] {3, 3}, 6, new int[] {0, 1}});
    }

    @ParameterizedTest
    @MethodSource("provideTestCases")
    void testTwoSum(int[] nums, int target, int[] expected) {
        assertArrayEquals(
                expected, new Solution().twoSum(nums, target), "Expected doesn't equal actual.");
    }
}
