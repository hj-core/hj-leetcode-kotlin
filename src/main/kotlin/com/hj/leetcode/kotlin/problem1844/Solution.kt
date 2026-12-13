package com.hj.leetcode.kotlin.problem1844

/**
 * LeetCode page: [1844. Replace All Digits with Characters](https://leetcode.com/problems/replace-all-digits-with-characters/);
 */
class Solution {
    // Complexity:
    // Time O(N) and Space O(N) where N is the length of s.
    fun replaceDigits(s: String): String {
        val s = s.toCharArray()
        for (i in 1..<s.size step 2) {
            s[i] = s[i - 1] + (s[i] - '0')
        }
        return String(s)
    }
}
