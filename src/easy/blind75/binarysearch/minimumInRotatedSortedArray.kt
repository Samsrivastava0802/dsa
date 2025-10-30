package easy.blind75.binarysearch


// min rotared
// nums = [3,4,5,1,2]
// output = 1
fun main() {
    val arr = intArrayOf(4,5,6,7,0,1,2)
    val result = findMin(arr)
    println(result)
}

fun findMin(nums: IntArray) : Int{

    var start = 0
    var end = nums.size - 1
    val n = nums.size
    while (start <= end) {
        val mid = (start + end) /2
        val left = (mid + n - 1)%n
        val right = (mid + 1)%n

        if( nums[mid] < nums[left] && nums[mid] < nums[right] ){
            return nums[mid]
        }
        if (nums[start] <= nums[end]){
            return nums[start]
        }
        else if (nums[start] <= nums[mid]){
            start = mid + 1
        } else{
            end = mid - 1
        }
    }
    return -1
}