package com.hj.leetcode.kotlin.problem1202

/**
 * LeetCode page: [1202. Smallest String With Swaps](https://leetcode.com/problems/smallest-string-with-swaps/);
 */
class Solution {
    // Complexity:
    // Time O(M+NLogN) and Space O(N) where N is the length of s and M is
    // the length of pairs.
    fun smallestStringWithSwaps(
        s: String,
        pairs: List<List<Int>>,
    ): String {
        val uf = UnionFind(s.length)
        for ((u, v) in pairs) {
            uf.union(u, v)
        }

        val nodeGroups = s.indices.groupBy { uf.find(it) }
        val result = s.toCharArray()
        for (group in nodeGroups.values) {
            val freq = IntArray(26)
            for (node in group) {
                freq[result[node] - 'a']++
            }

            val sortedNodes = group.sorted()
            var i = 0
            for (j in freq.indices) {
                repeat(freq[j]) {
                    result[sortedNodes[i]] = 'a' + j
                    i++
                }
            }
        }

        return String(result)
    }

    private class UnionFind(
        size: Int,
    ) {
        private val parent = IntArray(size) { it }
        private val rank = IntArray(size)

        fun find(x: Int): Int {
            if (parent[x] != x) {
                parent[x] = find(parent[x])
            }
            return parent[x]
        }

        fun union(
            x: Int,
            y: Int,
        ) {
            val x = find(x)
            val y = find(y)
            if (x == y) {
                return
            }

            when {
                rank[x] < rank[y] -> {
                    parent[x] = y
                }

                rank[x] > rank[y] -> {
                    parent[y] = x
                }

                else -> {
                    parent[y] = x
                    rank[x]++
                }
            }
        }
    }
}
