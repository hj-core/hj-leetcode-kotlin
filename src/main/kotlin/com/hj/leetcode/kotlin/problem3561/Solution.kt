package com.hj.leetcode.kotlin.problem3561

import kotlin.math.abs

/**
 * LeetCode page: [3561. Resulting String After Adjacent Removals](https://leetcode.com/problems/resulting-string-after-adjacent-removals/);
 */
class Solution {
    // Complexity:
    // Time O(N) and Space O(N) where N is the length of s.
    fun resultingString(s: String): String {
        val s = s.toCharArray()
        var len = 0
        for (c in s) {
            if (len == 0) {
                s[len] = c
                len++
                continue
            }

            val d = abs(c - s[len - 1])
            if (d == 1 || d == 25) {
                len--
            } else {
                s[len] = c
                len++
            }
        }
        return String(s, 0, len)
    }
}
