package com.hj.leetcode.kotlin.problem2262

/**
 * LeetCode page: [2262. Total Appeal of A String](https://leetcode.com/problems/total-appeal-of-a-string/);
 */
class Solution {
    // Complexity:
    // Time O(N+M) and Space O(M) where N is the length of s and M is the
    // size of allowed characters in s.
    fun appealSum(s: String): Long {
        val n = s.length
        val lastSeen = IntArray(26) { n }
        var currAppeal = 0L
        var sum = 0L
        for (i in n - 1 downTo 0) {
            val c = s[i] - 'a'
            currAppeal += lastSeen[c] - i
            lastSeen[c] = i
            sum += currAppeal
        }

        return sum
    }
}
