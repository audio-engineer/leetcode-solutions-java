package org.audioengineer.leetcode.binarysearch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/// 704. Binary Search.
///
/// [Description](https://leetcode.com/problems/binary-search/description/)
class SolutionTest {
    private static Stream<Object[]> provideTestCases() {
        return Stream.of(
                new Object[] {new int[] {2, 7, 9, 11, 15}, 9, 2},
                new Object[] {new int[] {2, 3, 4, 6}, 6, 3},
                new Object[] {new int[] {3, 4, 5, 6, 7, 8, 9, 10}, 8, 5});
    }

    @ParameterizedTest
    @MethodSource("provideTestCases")
    void testSearch(int[] nums, int target, int expected) {
        assertEquals(
                expected, new Solution().search(nums, target), "Expected doesn't equal actual.");
    }
}
