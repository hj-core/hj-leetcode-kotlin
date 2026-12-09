package com.hj.leetcode.kotlin.problem2301

/**
 * LeetCode page: [2301. Match Substring After Replacement](https://leetcode.com/problems/match-substring-after-replacement/);
 */
class Solution {
    // Complexity:
    // Time O(MN+Z) and Space O(Z) where M is the length of s, N is the length
    // of sub, and Z is the length of mappings.
    fun matchReplacement(
        s: String,
        sub: String,
        mappings: Array<CharArray>,
    ): Boolean {
        val mappings = mappings.mapTo(hashSetOf()) { key(it[0], it[1]) }
        val vagueMatch: (Int) -> Boolean = { i ->
            sub.indices.all { j ->
                sub[j] == s[i + j] || key(sub[j], s[i + j]) in mappings
            }
        }

        return (0..(s.length - sub.length)).any(vagueMatch)
    }

    private fun key(
        a: Char,
        b: Char,
    ): Int = a.code shl 8 or b.code
}
