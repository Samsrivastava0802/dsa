package easy.blind75.basics
fun main() {
    val temp = intArrayOf(2, 3, 5, 2, 9, 7, 1)
    val k = 3
    println(hen5(temp, k))
}

fun hen5(
nums: IntArray,
k: Int
): List<Int> {
    var answerList = mutableListOf<Int>()

    var answer = Int.MIN_VALUE
    for (i in nums.indices) {
        val tempList = mutableListOf<Int>()
        for (j in i until nums.size) {
            tempList.add(nums[j])
            if (tempList.size == k) {
                if (tempList.sum() > answer) {
                    answer = tempList.sum()
                    println("answerList before setting = $answerList")
                    answerList = tempList //sharing same memory address thats why to write
                    answerList = tempList.toMutableList()
                    println("answerList = $answerList")
                }
            }
        }
        println(tempList)
    }
    return answerList
}