package com.hj.leetcode.kotlin.problem3983

/**
 * LeetCode page: [3983. Subsequence After One Replacement](https://leetcode.com/problems/subsequence-after-one-replacement/);
 */
class Solution2 {
    // Complexity:
    // Time O(N) and Space O(1) where N is the length of t.
    fun canMakeSubsequence(
        s: String,
        t: String,
    ): Boolean {
        if (s.length > t.length) {
            return false
        }

        // Given an index i in t:
        // a is the maximum index in s such that s[..<a] is a subsequence of t[..<i]
        // without replacement.
        // b is the maximum index in s such that s[..<b] is a subsequence of t[..=i]
        // with one replacement.
        var a = 0
        var b = 1
        for (i in 1..<t.length) {
            if (b == s.length) {
                break
            }
            if (s[a] == t[i - 1]) {
                a++
            }
            if (s[b] == t[i]) {
                b++
            }
            b = maxOf(b, a + 1)
        }

        return b >= s.length
    }
}
