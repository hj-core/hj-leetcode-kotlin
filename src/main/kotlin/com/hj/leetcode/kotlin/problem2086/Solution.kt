package com.hj.leetcode.kotlin.problem2086

/**
 * LeetCode page: [2086. Minimum Number of Food Buckets to Feed the Hamsters](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/);
 */
class Solution {
    // Complexity:
    // Time O(N) and Space O(1) where N is the length of hamsters.
    fun minimumBuckets(hamsters: String): Int {
        var minBuckets = 0
        var i = 0
        while (i < hamsters.length) {
            when {
                hamsters[i] == '.' -> {
                    i++
                }

                hamsters.getOrNull(i + 1) == '.' -> {
                    minBuckets++
                    i += 3
                }

                hamsters.getOrNull(i - 1) == '.' -> {
                    minBuckets++
                    i++
                }

                else -> {
                    return -1
                }
            }
        }

        return minBuckets
    }
}
