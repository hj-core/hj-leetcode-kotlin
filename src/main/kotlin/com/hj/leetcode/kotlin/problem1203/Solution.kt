package com.hj.leetcode.kotlin.problem1203

/**
 * LeetCode page: [1203. Sort Items by Groups Respecting Dependencies](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/);
 */
class Solution {
    // Complexity:
    // Time O(n+m+E) and Space O(n+m+E) where E is the flattened length of
    // beforeItems.
    fun sortItems(
        n: Int,
        m: Int,
        group: IntArray,
        beforeItems: List<List<Int>>,
    ): IntArray {
        // Besides the original n nodes, each group gets a starting node
        // and an ending node.
        val totalNodes = n + m * 2
        val adjacencyList = Array(totalNodes) { mutableListOf<Int>() }

        // Link the end node to the start node for each group
        for (groupStart in n..<totalNodes step 2) {
            val groupEnd = groupStart + 1
            adjacencyList[groupEnd].add(groupStart)
        }

        // Constrain member nodes between the group start and group end
        for ((node, group) in group.withIndex()) {
            if (group != -1) {
                val groupStart = n + group * 2
                val groupEnd = n + group * 2 + 1
                adjacencyList[node].add(groupStart)
                adjacencyList[groupEnd].add(node)
            }
        }

        // Constrain each node to before its prerequisites
        for ((node, prerequisites) in beforeItems.withIndex()) {
            val after = if (group[node] == -1) node else n + group[node] * 2
            for (pre in prerequisites) {
                if (node == pre) {
                    return intArrayOf()
                }

                if (group[pre] == group[node]) {
                    adjacencyList[node].add(pre)
                } else {
                    val before = if (group[pre] == -1) pre else n + group[pre] * 2 + 1
                    adjacencyList[after].add(before)
                }
            }
        }

        // Perform topological sort to find a valid order or detect a cycle
        val topology = mutableListOf<Int>()
        val visited = BooleanArray(totalNodes)
        val inPath = BooleanArray(totalNodes)
        for (groupEnd in n + 1..<totalNodes step 2) {
            val hasCycle =
                dfs(
                    groupEnd,
                    adjacencyList,
                    inPath,
                    visited,
                    topology,
                )
            if (hasCycle) {
                return intArrayOf()
            }
        }
        for (node in 0..<n) {
            val hasCycle =
                dfs(
                    node,
                    adjacencyList,
                    inPath,
                    visited,
                    topology,
                )
            if (hasCycle) {
                return intArrayOf()
            }
        }

        return topology.filter { it < n }.toIntArray()
    }

    // Adds nodes to `topology` in topological order and returns whether
    // a cycle was encountered.
    private fun dfs(
        node: Int,
        adjacencyList: Array<MutableList<Int>>,
        inPath: BooleanArray,
        visited: BooleanArray,
        topology: MutableList<Int>,
    ): Boolean {
        if (inPath[node]) {
            return true
        }
        if (visited[node]) {
            return false
        }

        inPath[node] = true
        visited[node] = true
        for (next in adjacencyList[node]) {
            val hasCycle = dfs(next, adjacencyList, inPath, visited, topology)
            if (hasCycle) {
                return true
            }
        }
        inPath[node] = false
        topology.add(node)
        return false
    }
}
