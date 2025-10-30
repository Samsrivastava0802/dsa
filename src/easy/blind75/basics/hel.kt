package easy.blind75.basics

fun main() {
    val temp = intArrayOf(12, -1, -7, 8, -15, 30, 16, 28)
    val k = 3
    println(hel2(temp, k))
}

fun hel(nums: IntArray, k: Int): List<Int> {
    var answerList = mutableListOf<Int>()
    var i = 0
    var j = 0
  //  val tempList = mutableListOf<Int>()
    while (j < nums.size) {
     //   tempList.add(nums[j])
        if ((j - i + 1) < k) {
            j++
        } else if ((j - i + 1) == k) { // [12,-1,-7]
            // [30, 16, 28]
            //    var mark = false
            for (x in i..j) { // x = 0..3  = 0,1,2
                if (nums[x] < 0) {
                    // mark = true
                    answerList.add(nums[x]) // [-1,-7]
                    break
                } else {
                    if (x == j) answerList.add(0)
                }
            }
            // if (!mark) answerList.add(0)
            i++
            j++
        }
    }
  //  println("templist = $tempList")
    return answerList
}

fun hel2(nums: IntArray, k: Int): List<Int> {
    var answerList = mutableListOf<Int>()
    var i = 0
    var j = 0
    val tempList = mutableListOf<Int>()
    while (j < nums.size) {
        tempList.add(nums[j])
        if ((j - i + 1) < k) {
            j++
        } else if ((j - i + 1) == k) {
            //     val temp = intArrayOf(12, -1, -7, 8, -15, 30, 16, 28)
            println("tempList = $tempList")
            var flag = false
            for (x in tempList.indices) {
                if (tempList[x] < 0) {
                    answerList.add(tempList[x])
                    flag = true
                    break
                }
            }

            if (!flag) answerList.add(0)
            println("answerList = $answerList")
            // remove
            tempList.remove(nums[i])
            i++
            j++
        }
    }
    return answerList
}


