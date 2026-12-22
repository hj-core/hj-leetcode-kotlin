package com.hj.leetcode.kotlin.problem3545

/**
 * LeetCode page: [3545. Minimum Deletions for At Most K Distinct Characters](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/);
 */
class Solution {
    // Complexity:
    // Time O(N+MLogM) and Space O(M) where N is the length of s and M is the number
    // of allowed characters in s.
    fun minDeletion(
        s: String,
        k: Int,
    ): Int {
        val freq = IntArray(26)
        for (c in s) {
            freq[c - 'a']++
        }

        freq.sortDescending()
        val keptLen = (0..<minOf(freq.size, k)).sumOf { freq[it] }
        return s.length - keptLen
    }
}
