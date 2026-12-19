package com.hj.leetcode.kotlin.problem1961

/**
 * LeetCode page: [1961. Check If String Is a Prefix of Array](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/);
 */
class Solution {
    // Complexity:
    // Time O(N+M) and Space O(1) where N is the length of s and M is
    // the length of words.
    fun isPrefixString(
        s: String,
        words: Array<String>,
    ): Boolean {
        var i = 0
        for (word in words) {
            if (!s.startsWith(word, i)) {
                return false
            }
            i += word.length
            if (i == s.length) {
                return true
            }
        }

        return false
    }
}
