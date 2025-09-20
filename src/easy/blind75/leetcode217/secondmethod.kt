package easy.blind75.leetcode217



fun main() {
    val arr = intArrayOf(1, 1, 2, 3)
    println(containsDuplicates(arr))
}
fun containsDuplicates(nums: IntArray): Boolean {
    val a = hashMapOf<Int,Int>()
    for (i in nums.indices){
        if (a.containsKey(nums[i])){
            return true
        }
        else{
            a[nums[i]] = 1
        }
    }
    return false

}


/*
package easy.blind75.pratice

fun main() {
    val nums = intArrayOf(1, 1, 1, 2, 2, 3)
    val k = 2
    println(topKFrequent(nums, k).toList())
}

fun topKFrequent(nums: IntArray, k: Int): IntArray {
    val hm1 = hashMapOf<Int, Int>()

    // Populate hashmap with frequency counts
    for (i in nums.indices) {
        if (hm1.containsKey(nums[i])) {
            hm1[nums[i]] = hm1[nums[i]]!! + 1
        } else {
            hm1[nums[i]] = 1
        }
    }

    // Sort entries by frequency in descending order
    val sorted = hm1.entries.sortedByDescending { it.value }

    // Take top k keys
    val result = sorted.take(k).map { it.key }

    return result.toIntArray()
}


 */

