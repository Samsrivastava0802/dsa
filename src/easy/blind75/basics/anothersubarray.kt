package easy.blind75.basics

fun main(){
    val a = intArrayOf(1,2,3,4,5,6)
    val k = 3
    println(hi(a,k))
}

fun hi(nums: IntArray, k: Int) : Int{
    var i = 0
    var j = 0
    var sum = 0
    var answer = Int.MIN_VALUE

    while (j < nums.size-1){
        sum += nums[j]
        if ((j - i + 1) < k){
            j++
        }
        else if ((j - i + 1) == k){
            answer = Math.max(answer,sum)
            sum -= nums[i]
            i++
            j++
        }
    }
    return answer
}