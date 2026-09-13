package org.audioengineer.leetcode.validanagram;

import java.util.Arrays;

/// 242. Valid Anagram.
///
/// [Description](https://leetcode.com/problems/valid-anagram/description/)
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        final int[] freqS = new int[26];
        final int[] freqT = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freqS[s.charAt(i) - 'a']++;
            freqT[t.charAt(i) - 'a']++;
        }

        return Arrays.equals(freqS, freqT);
    }
}
