package easy.blind75.basics

fun main() {
    val temp = intArrayOf(2, 3, 5, 2, 9, 7, 1)
    val k = 3
    println(
        hen(
            temp,
            k
        )
    )

//    val list1 = mutableListOf<Int>(1, 2, 3, 4, 5)
//    val list2 = list1.toMutableList()
//    list1.removeAt(0)
//    println(list1)
//    println(list2)
//    println(System.identityHashCode(list1)) //
//    println(System.identityHashCode(list2)) //
}

fun hen(nums: IntArray, k: Int): List<List<Int>> {
    val answerList = mutableListOf<MutableList<Int>>() // 2
    for (i in nums.indices) {
        val tempList = mutableListOf<Int>()
        for (j in i until nums.size) {
            tempList.add(nums[j])
            if (tempList.size == k) {
              answerList.add(tempList.toMutableList())
           }
        }
    }
    return answerList
}

fun hen2(
    nums: IntArray,
    k: Int
): List<Int> {
    var answerList = mutableListOf<Int>() // 2
    var answer = Int.MIN_VALUE
    for (i in nums.indices) {
        val tempList = mutableListOf<Int>()
        for (j in i until nums.size) {
            tempList.add(nums[j])
            if (tempList.size == k) {
                //  answer = Math.max(answer, tempList.sum())
                if (tempList.sum() > answer) {
                    answer = tempList.sum()
                    answerList = tempList.toMutableList()
                }
            }
        }
    }
    //  println(answer)
    return answerList
}
