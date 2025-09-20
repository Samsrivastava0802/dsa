package easy.blind75.pratice


fun main() {
    val arr = intArrayOf(2, 7, 11, 15)
    val target = 30
    twoSums(arr, target)
}

fun twoSums(nums: IntArray, target: Int): IntArray {
    val a = hashMapOf<Int, Int>()

    for (i in nums.indices) {
        val b = target - nums[i]

        if (a.containsKey(b)) {
            return intArrayOf(a[b]!!, i)
        }
        a[nums[i]] = i
    }
    return intArrayOf()

}