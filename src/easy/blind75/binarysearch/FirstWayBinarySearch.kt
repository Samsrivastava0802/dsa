package easy.blind75.binarysearch

fun main() {
    val arr = intArrayOf(20, 17, 15, 14, 13, 12, 5, 9, 4, 6)
    val target = 4
    val result = search(arr, target)
    println(result)

}

fun search(nums: IntArray, target: Int): Int {

    var start = 0
    var end = nums.size - 1

    while (start <= end ){
        var midIndex = (start + end) / 2

       if (nums[midIndex] == target){
           return midIndex
       }
        else if (nums[midIndex] > target){
            start = midIndex + 1
        }
        else{
            end = midIndex - 1
        }
    }
    return -1
}