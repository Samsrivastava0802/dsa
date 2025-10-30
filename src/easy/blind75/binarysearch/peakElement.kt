package easy.blind75.binarysearch


//peak elwment
fun main() {
     val arr = intArrayOf(1, 2, 1, 3, 5, 6, 4)
    //[1,2,3,4,6]
   // val arr = intArrayOf(1)
    println(findPeakElement(arr))
}

fun findPeakElement(nums: IntArray): Int {

    if(nums.size == 1) return 0
    var start = 0
    var end = nums.size - 1
    while (start <= end) {
        var mid = (start + end) / 2
        if (mid > 0 && mid < nums.size - 1) {
            if (nums[mid] > nums[mid - 1] && nums[mid] > nums[mid + 1])
                return mid
            else if (nums[mid - 1] > nums[mid]) {
                end = mid - 1
            } else {
                start = mid + 1
            }
        }
        else if (mid == 0) {

            return if (nums[0] > nums[1])
                0
            else 1
        }
        else if (mid == nums.size -1)
            if (nums.size -1 > nums.size -2){
                return nums.size-1
            }else{

            }
    }
    return -1
}