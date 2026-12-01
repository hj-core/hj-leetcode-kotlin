package com.hj.leetcode.kotlin.problem1357

/**
 * LeetCode page: [1357. Apply Discount Every n Orders](https://leetcode.com/problems/apply-discount-every-n-orders/);
 */
class Solution

class Cashier(
    private val n: Int,
    discount: Int,
    products: IntArray,
    prices: IntArray,
) {
    private var orderNumber = 0
    private val discount = 1 - discount / 100.0
    private val productPrice = IntArray(products.max() + 1)

    init {
        for ((i, id) in products.withIndex()) {
            productPrice[id] = prices[i]
        }
    }

    // Complexity:
    // Time O(N) and Space O(1) where N is the length of product.
    fun getBill(
        product: IntArray,
        amount: IntArray,
    ): Double {
        val subtotal =
            product.foldIndexed(0.0) { i, subtotal, id ->
                subtotal + productPrice[id] * amount[i]
            }
        orderNumber++
        return if (orderNumber % n == 0) subtotal * discount else subtotal
    }
}
