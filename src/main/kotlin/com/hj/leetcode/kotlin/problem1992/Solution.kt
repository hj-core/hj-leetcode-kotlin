package com.hj.leetcode.kotlin.problem1992

/**
 * LeetCode page: [1992. Find All Groups of Farmland](https://leetcode.com/problems/find-all-groups-of-farmland/);
 */
class Solution {
    // Complexity:
    // Time O(MN) and Space O(MN) where M and N are the number of rows and the
    // number of columns of land.
    fun findFarmland(land: Array<IntArray>): Array<IntArray> {
        val m = land.size
        val n = land[0].size
        val groups = mutableListOf<IntArray>()
        // groupIndex[c]@r := the index of the group that land[r][c] belongs to
        val groupIndex = IntArray(n + 1) { -1 }
        for (r in m - 1 downTo 0) {
            for (c in n - 1 downTo 0) {
                if (land[r][c] == 0) {
                    groupIndex[c] = -1
                    continue
                }
                val index = maxOf(groupIndex[c], groupIndex[c + 1])
                if (index < 0) {
                    groupIndex[c] = groups.size
                    groups.add(intArrayOf(r, c, r, c))
                } else {
                    groupIndex[c] = index
                    groups[index][0] = minOf(groups[index][0], r)
                    groups[index][1] = minOf(groups[index][1], c)
                }
            }
        }
        return groups.toTypedArray()
    }
}
