package org.audioengineer.leetcode.p0020validparentheses;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/// 20. Valid Parentheses.
///
/// [Description](https://leetcode.com/problems/valid-parentheses/description/)
class Solution {
    public boolean isValid(String s) {
        final Map<Character, Character> pairs = new ConcurrentHashMap<>();

        pairs.put('(', ')');
        pairs.put('{', '}');
        pairs.put('[', ']');

        final Deque<Character> stack = new ArrayDeque<>();

        for (final char character : s.toCharArray()) {
            if (pairs.containsKey(character)) {
                stack.push(character);
            }

            if (pairs.containsValue(character)) {
                if (stack.isEmpty()) {
                    return false;
                }

                final char openingBracket = stack.pop();

                if (openingBracket == '(' && character == pairs.get('(')
                        || openingBracket == '{' && character == pairs.get('{')
                        || openingBracket == '[' && character == pairs.get('[')) {
                    continue;
                }

                return false;
            }
        }

        return stack.isEmpty();
    }
}
