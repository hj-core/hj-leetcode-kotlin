package com.hj.leetcode.kotlin.problem1201

/**
 * LeetCode page: [1201. Ugly Number III](https://leetcode.com/problems/ugly-number-iii/);
 */
class Solution {
    // Complexity:
    // Time O(Log(nM)+LogP) and Space O(1) where M is the minimum of a, b and c,
    // and P is the product of a, b and c.
    fun nthUglyNumber(
        n: Int,
        a: Int,
        b: Int,
        c: Int,
    ): Int {
        val a = a.toLong()
        val b = b.toLong()
        val c = c.toLong()
        val inclusionExclusion =
            longArrayOf(
                a,
                b,
                c,
                -lcm(a, b),
                -lcm(b, c),
                -lcm(c, a),
                lcm(b, lcm(c, a)),
            )

        // Binary search for the nth ugly number in the range [left, right + 1]
        var left = 1L
        var right = minOf(a, b, c) * n
        while (left <= right) {
            val mid = (left + right) ushr 1
            val count = inclusionExclusion.sumOf { mid / it }
            if (count < n) {
                left = mid + 1
            } else {
                right = mid - 1
            }
        }
        return left.toInt()
    }

    private fun lcm(
        a: Long,
        b: Long,
    ): Long = a / gcd(a, b) * b

    private fun gcd(
        a: Long,
        b: Long,
    ): Long {
        if (b == 0L) {
            return a
        }
        var a = a
        var b = b
        while (b != 0L) {
            a = b.also { b = a % b }
        }
        return a
    }
}
