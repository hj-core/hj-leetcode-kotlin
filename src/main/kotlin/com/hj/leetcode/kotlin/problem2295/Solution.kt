package com.hj.leetcode.kotlin.problem2295

/**
 * LeetCode page: [2295. Replace Elements in an Array](https://leetcode.com/problems/replace-elements-in-an-array/);
 */
class Solution {
    // Complexity:
    // Time O(N+M) and Space O(N) where N is the length of nums and M is
    // the length of operations.
    fun arrayChange(
        nums: IntArray,
        operations: Array<IntArray>,
    ): IntArray {
        val nums = nums.clone()
        val valueIndex = nums.indices.associateByTo(hashMapOf()) { nums[it] }
        for ((u, v) in operations) {
            val i = checkNotNull(valueIndex.remove(u))
            nums[i] = v
            valueIndex[v] = i
        }

        return nums
    }
}
