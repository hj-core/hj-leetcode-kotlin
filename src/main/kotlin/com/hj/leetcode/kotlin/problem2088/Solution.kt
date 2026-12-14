package com.hj.leetcode.kotlin.problem2088

/**
 * LeetCode page: [2088. Count Fertile Pyramids in a Land](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/);
 */
class Solution {
    // Complexity:
    // Time O(MN) and Space O(N) where M and N are the number of rows and
    // the number of columns of grid.
    fun countPyramids(grid: Array<IntArray>): Int = count(grid) + count(grid, true)

    private fun count(
        grid: Array<IntArray>,
        inverse: Boolean = false,
    ): Int {
        val m = grid.size
        val n = grid[0].size
        // dp[c]@r := the max depth of a pyramid with its apex at (r, c)
        val dp = IntArray(n)
        var result = 0
        val rowRange = if (inverse) 0..<m else (m - 1) downTo 0
        for (r in rowRange) {
            var prevLeft = dp[0]
            dp[0] = grid[r][0]
            for (c in 1..<(n - 1)) {
                prevLeft =
                    dp[c].also {
                        dp[c] = if (grid[r][c] == 0) 0 else 1 + minOf(prevLeft, dp[c], dp[c + 1])
                        result += dp[c] - grid[r][c]
                    }
            }
            dp[n - 1] = grid[r][n - 1]
        }
        return result
    }
}
