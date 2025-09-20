package easy.blind75.leetcode217

fun main() {
    val arr = intArrayOf(10, 3, 40, 20, 50, 80, 70)
    val target = 40
    val result = findTarget(arr, target)
    println(result)
}

fun findTarget(nums: IntArray, target: Int): Int {
    var start = 0
    var end = nums.size - 1

    while (start <= end) {
        val midIndex = (start + end) / 2

        // Check mid, mid-1, and mid+1 safely
        if (nums[midIndex] == target) return midIndex
        if (midIndex - 1 >= start && nums[midIndex - 1] == target) return midIndex - 1
        if (midIndex + 1 <= end && nums[midIndex + 1] == target) return midIndex + 1

        // Move search window
        if (target > nums[midIndex]) {
            start = midIndex + 2
        } else {
            end = midIndex - 2
        }
    }
    return -1
}
