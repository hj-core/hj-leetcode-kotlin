package com.hj.leetcode.kotlin.problem3983

/**
 * LeetCode page: [3983. Subsequence After One Replacement](https://leetcode.com/problems/subsequence-after-one-replacement/);
 */
class Solution {
    // Complexity:
    // Time O(N) and Space O(N) where N is the length of t.
    fun canMakeSubsequence(
        s: String,
        t: String,
    ): Boolean {
        if (s.length > t.length) {
            return false
        }

        // maxSuffix[i] := the maximum j such that s[i..] is a subsequence of
        // t[j..]. A negative value means no such j exists.
        val maxSuffix = IntArray(s.length + 1)
        var j = t.length
        maxSuffix[s.length] = j
        for (i in s.indices.reversed()) {
            j--
            while (0 <= j && t[j] != s[i]) {
                j--
            }

            maxSuffix[i] = j
        }

        if (maxSuffix[1] > 0) {
            return true
        }

        // minPrefix[i] := the minimum j such that s[..=i] is a subsequence of
        // t[..=j]. A value greater >= t.length means no such j exists.
        var minPrefix = -1
        for (i in 0..<(s.length - 1)) {
            minPrefix++
            while (minPrefix < t.length && t[minPrefix] != s[i]) {
                minPrefix++
            }
            if (minPrefix == t.length) {
                break
            }

            if (maxSuffix[i + 2] > minPrefix + 1) {
                return true
            }
        }

        return false
    }
}
