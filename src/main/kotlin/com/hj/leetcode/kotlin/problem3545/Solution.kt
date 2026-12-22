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
        return if (k < freq.size / 2) {
            s.length - (0..<k).sumOf { freq[it] }
        } else {
            (k..<freq.size).sumOf { freq[it] }
        }
    }
}
