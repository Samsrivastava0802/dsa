package easy.blind75.binarysearch
// minn pages
fun main() {
    val arr = intArrayOf(15, 17, 20)
    val x = 5
    val result = findPages(arr, x)
    println(result)
}


fun findPages(nums : IntArray, k : Int ): Int{

    if (k > nums.size) return -1
   var largestElement = 0
    var sum = 0
    for (i in nums.indices){
        if (nums[i] > largestElement){
            largestElement = nums[i]
        }
    }
    for (j in nums.indices){
        nums[j] + sum
        sum += nums[j]
    }
    var start = largestElement
    var end = sum
    var answer = Int.MAX_VALUE
    while (start <= end){
        var mid = (start + end)/2
        if (validationCheck(mid,nums,k)){
            answer = Math.min(answer, mid)
            end = mid - 1
        }
        else{
            start = mid + 1
        }
    }
    return answer
}

fun validationCheck(mid : Int, nums : IntArray, k: Int) : Boolean{
    var totalCount = 0
    var numOfStudent = 1
    for (i in nums.indices){
        if ((nums[i] + totalCount) > mid ){
            numOfStudent++
            totalCount = 0
        }
        totalCount += nums[i]
        if(numOfStudent > k){
            return false
        }
    }
    return true
}