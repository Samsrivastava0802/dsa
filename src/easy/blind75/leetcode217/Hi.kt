package easy.blind75.leetcode217


fun main() {
    val arr = intArrayOf(1, 1, 2, 3)
    println(containsDuplicate(arr))
}

fun containsDuplicate(nums: IntArray): Boolean {
    for (i in nums.indices) {
        println("i = $i")
        for (j in i + 1 until nums.size) {
            println("j = $j")
            if (nums[i] == nums[j]) {
                println("line no 15")
                return true
            }
        }
    }
    return false
}

/*

 */