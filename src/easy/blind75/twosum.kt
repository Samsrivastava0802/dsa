package easy.blind75


fun main() {
    val arr = intArrayOf(2, 7, 11, 15)
    val target = 30
    twoSum(arr, target)

}

fun twoSum(nums: IntArray, target: Int): IntArray {
    for (i in nums.indices) {
        for (j in i + 1 until nums.size) {
            if (nums[i] + nums[j] == target) {
                return intArrayOf(i, j)
            }
        }
    }
    return intArrayOf()
}

