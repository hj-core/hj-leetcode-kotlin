package com.hj.leetcode.kotlin.problem278

/**
 * LeetCode page: [278. First Bad Version](https://leetcode.com/problems/first-bad-version/);
 */
class Solution : VersionControl() {
    // Complexity:
    // Time O(Log n) and Space O(1), assuming `isBadVersion` has a constant time and
    // space complexity.
    override fun firstBadVersion(n: Int): Int {
        // Binary search for the first bad version in the range [left, right]
        var left = 0
        var right = n
        while (left < right) {
            val mid = (left + right) ushr 1
            if (isBadVersion(mid)) {
                right = mid
            } else {
                left = mid + 1
            }
        }

        return left
    }
}

open class VersionControl {
    fun isBadVersion(n: Int): Boolean = throw NotImplementedError()

    open fun firstBadVersion(n: Int): Int = throw NotImplementedError()
}
