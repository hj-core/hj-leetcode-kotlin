package com.hj.leetcode.kotlin.problem2076

/**
 * LeetCode page: [2076. Process Restricted Friend Requests](https://leetcode.com/problems/process-restricted-friend-requests/);
 */
class Solution {
    // Complexity:
    // Time O(n+NM) and Space O(n+N) where M is the length of restrictions
    // and N is the length of requests.
    fun friendRequests(
        n: Int,
        restrictions: Array<IntArray>,
        requests: Array<IntArray>,
    ): BooleanArray {
        val uf = UnionFind(n)
        val successful = BooleanArray(requests.size)
        for ((i, request) in requests.withIndex()) {
            val (u, v) = request
            val acted = !uf.isConnected(u, v)
            val succeeded =
                !acted ||
                    restrictions.none { (x, y) ->
                        (uf.isConnected(u, x) && uf.isConnected(v, y)) ||
                            (uf.isConnected(u, y) && uf.isConnected(v, x))
                    }
            if (succeeded) {
                successful[i] = true
                uf.union(u, v)
            }
        }
        return successful
    }

    private class UnionFind(
        size: Int,
    ) {
        private val parent = IntArray(size) { it }
        private val rank = IntArray(size)

        private fun find(x: Int): Int {
            if (parent[x] != x) {
                parent[x] = find(parent[x])
            }
            return parent[x]
        }

        fun union(
            x: Int,
            y: Int,
        ) {
            val xp = find(x)
            val yp = find(y)
            if (xp == yp) {
                return
            }

            val xpRank = rank[xp]
            val ypRank = rank[yp]
            when {
                xpRank < ypRank -> {
                    parent[xp] = yp
                }

                xpRank > ypRank -> {
                    parent[yp] = xp
                }

                else -> {
                    parent[yp] = xp
                    rank[xp]++
                }
            }
        }

        fun isConnected(
            x: Int,
            y: Int,
        ): Boolean = find(x) == find(y)
    }
}
