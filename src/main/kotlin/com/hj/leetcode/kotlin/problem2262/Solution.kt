package com.hj.leetcode.kotlin.problem2262

/**
 * LeetCode page: [2262. Total Appeal of A String](https://leetcode.com/problems/total-appeal-of-a-string/);
 */
class Solution {
    // Complexity:
    // Time O(N+M) and Space O(M) where N is the length of s and M is the
    // size of allowed characters in s.
    fun appealSum(s: String): Long {
        var result = 0L
        var currAppeal = 0L // The appeal sum of all subarrays starting at i
        val lastSeen = IntArray(26) { s.length }
        for (i in s.indices.reversed()) {
            val c = s[i] - 'a'
            currAppeal += lastSeen[c] - i
            lastSeen[c] = i
            result += currAppeal
        }

        return result
    }
}
