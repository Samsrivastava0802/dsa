package easy.blind75.binarysearch

// fiest and last

//nums = [5,7,7,8,8,10], target = 8
// output = [3,4]
fun main() {
    val arr = intArrayOf(5,7,7,8,8,10)
    val target = 8
    val result = searchRange(arr, target)
    println(result.toList())
}

fun searchRange(nums: IntArray, target: Int): IntArray {

    var start = 0
    var end = nums.size - 1
    var result1 = -1
    var result2 = -1

    while (start <= end){
        val midIndex = (start + end) / 2

        if (nums[midIndex] == target) {
            result1 = midIndex
            end = midIndex - 1
        }
        else if (nums[midIndex] > target){
            end = midIndex - 1
        }
        else {
            start = midIndex + 1
        }
    }
    start = 0
    end = nums.size - 1
    while (start <= end){
        val midIndex = (start + end) / 2

        if (nums[midIndex] == target) {
            result2 = midIndex
            start = midIndex + 1
        }
        else if (nums[midIndex] > target){
            end = midIndex - 1
        }
        else{
            start = midIndex+ 1
        }
    }
  return intArrayOf(result1, result2)
}