package com.hj.leetcode.kotlin.problem1796

/**
 * LeetCode page: [1796. Second Largest Digit in a String](https://leetcode.com/problems/second-largest-digit-in-a-string/);
 */
class Solution {
    // Complexity:
    // Time O(N) and Space O(1) where N is the length of s.
    fun secondHighest(s: String): Int {
        val seen = BooleanArray(11)
        for (c in s) {
            seen[minOf(c - '0', 10)] = true
        }

        return (9 downTo 0).filter { seen[it] }.getOrElse(1) { -1 }
    }
}
