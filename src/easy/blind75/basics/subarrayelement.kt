package easy.blind75.basics

fun main() {
    val temp = intArrayOf(1,2,3,4,5,6)
    val k = 3
    println(cat(temp,k))
}

fun cat(nums :IntArray, k : Int) : List<Int> {
    var i = 0
    var j = 0
    var sum = 0
    val answerList = mutableListOf<Int>()
    var answer = Int.MIN_VALUE

    while (j<nums.size){
        sum += nums[j]
        if ((j - i + 1) < k){
            j++
        }
        else if ((j - i + 1) == k){
            if (sum > answer){
                answer = sum
                answerList.clear()
                for (x in i..j){
                    answerList.add(nums[x])
                }
            }
            sum -= nums[i]
            i++
            j++
        }
    }
return  answerList
}