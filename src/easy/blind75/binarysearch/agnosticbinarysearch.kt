package easy.blind75.binarysearch
// agnostic
fun main() {
    //val arr = intArrayOf(20, 17, 15, 14, 13, 12, 5, 9, 4, 6)
    val arr = intArrayOf(6,8,22,77,450,900,5333)
    val target = 21
    val result = search2(arr, target)
    println(result)


}

fun search2(nums: IntArray, target: Int) : Int{

    if (nums[0] < nums[nums.size - 1]){
        var start = 0
        var end = nums.size - 1
        while (start <= end ){
            var midIndex = (start + end) / 2

            if (nums[midIndex] == target){
                return midIndex
            }
            else if (nums[midIndex] > target){
                end = midIndex + 1
            }
            else{
                start = midIndex - 1
            }
        }
    } else{
        var start = 0
        var end = nums.size - 1
        while (start <= end) {
            val midIndex = (start + end) / 2

            if (nums[midIndex] == target) {
                return midIndex
            } else if (nums[midIndex] < target) {
                end = midIndex - 1
            } else {
                start = midIndex + 1
            }
        }
    }
    return  -1
}