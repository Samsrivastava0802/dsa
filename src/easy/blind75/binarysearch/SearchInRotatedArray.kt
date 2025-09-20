package easy.blind75.binarysearch

/*
Input: nums = [4,5,6,7,0,1,2], target = 0
Output: 4
 */

    fun main() {
        val arr = intArrayOf(4, 5, 6, 7, 0, 1, 2)
        val target = 0
        val result = search6(arr, target)
        println(result)
    }

    fun search6(nums: IntArray, target: Int): Int  {
        var start = 0
        var end = nums.size - 1
        val n = nums.size
        var mid = -1

        while (start <= end) {
            mid = (start + end) / 2
            val left = (mid + n - 1) % n
            val right = (mid + 1) % n

            if (nums[mid] < nums[left] && nums[mid] < nums[right]) {
                break
            }

            if (nums[start] <= nums[mid] && nums[mid] > nums[end]) {
                start = mid + 1
            } else {
                end = mid - 1
            }
        }
        val leftSearch = binary(nums, target, 0, mid - 1)
        val rightSearch = binary(nums, target, mid, nums.size - 1)

        return if (leftSearch != -1) leftSearch else rightSearch
    }

    fun binary(nums: IntArray, target: Int, start: Int, end: Int): Int {
        var s = start
        var e = end

        while (s <= e) {
            val midIndex = (s + e) / 2

            if (nums[midIndex] == target) {
                return midIndex
            } else if (nums[midIndex] > target) {
                e = midIndex - 1
            } else {
                s = midIndex + 1
            }
        }
        return -1
    }
/*

 if (arr[mid] == x) {
            return mid
        }
        if (arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) {
            peakElement = mid
        }
 */