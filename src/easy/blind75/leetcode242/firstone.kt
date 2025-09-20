package easy.blind75.leetcode242

/*
Given an integer array nums, return true if any value appears at least twice in the array,
and return false if every element is distinct.

Input: nums = [1,2,3,1]

Output: true

Explanation:

The element 1 occurs at the indices 0 and 3.
 */


fun main(){
   val a = 7/6
    val b = 6%7
    println(b)
}

fun firstOne(nums : IntArray) : Boolean {

    for (i in nums.indices){
        for (j in i + 1 until nums.size){
            if(nums[i] == nums[j]){
                return true
            }
        }
    }
    return false
}
/*
class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
         val answer = IntArray(k)
    val hm1 = hashMapOf<Int, Int>()
    for (i in nums.indices) {
        if (hm1.containsKey(nums[i])) {
            hm1[nums[i]] = hm1[nums[i]]!! + 1
        } else {
            hm1[nums[i]] = 1
        }
    }
    val sorted = hm1.entries.sortedByDescending  { it.value }
    for (i in 0 until k ){
       answer[i] = sorted[i].key
       println(sorted[i].key)
   }
    return answer
    }
}

fun main() {
    val k = 2
    val nums = intArrayOf(1, 1, 1, 2, 2, 3)
    topKFrequent(nums, k)
}

fun topKFrequent(nums: IntArray, k: Int): IntArray {
    val hm = hashMapOf<Int, Int>()
    for (num in nums) {
        hm[num] = hm.getOrDefault(num, 0) + 1
    }

    // Sort by frequency (value), not key
    val sorted = hm.entries.sortedByDescending { it.value }

    val result = IntArray(k)
    for (i in 0 until k) {
        result[i] = sorted[i].key
        println(result[i])
    }
    return result
}
while(end > = start) {


fun search(nums: IntArray, target: Int): Int {
    var start = 0
    var end = nums.size - 1

    while (end >= start) {
        var midIndex = (start + end) / 2

        if (nums[midIndex] == target) {
            return midIndex
        }

        if (nums[midIndex] > target) {
            end = midIndex - 1
        } else {
            start = midIndex + 1
        }
    }

    return -1
}
package easy.blind75.binarysearch

fun main() {
    val arr = intArrayOf(-1, 0, 3, 5, 9, 12)
    val target = 9
    val result = search(arr, target)
    println(result)
}

fun search(nums: IntArray, target: Int): Int {
    var start = 0
    var end = nums.size - 1

    while (end >= start) {
        val midIndex = (start + end) / 2

        if (nums[midIndex] == target) {
            return midIndex
        }
        if (nums[midIndex] > target) {
            end = midIndex - 1
        } else {
            start = midIndex + 1
        }
    }
    return -1
}
fun search(nums: IntArray, target: Int): Int {
    var start = 0
    var end = nums.size - 1

    while (start <= end) {
        val midIndex = (start + end) / 2

        if (nums[midIndex] == target) {
            return midIndex
        } else if (nums[midIndex] > target) {
            // In descending order, go right
            start = midIndex + 1
        } else {
            // In descending order, go left
            end = midIndex - 1
        }
    }
    return -1
}


package easy.blind75.binarysearch

fun main() {
    val arr = intArrayOf(5, 7, 7, 8, 8, 10)
    val target = 8
    val result = searchRange(arr, target)
    println(result.toList())
}

fun searchRange(nums: IntArray, target: Int): IntArray {
    var result1 = -1
    var result2 = -1

    // First occurrence
    var start = 0
    var end = nums.size - 1
    while (start <= end) {
        val mid = (start + end) / 2
        if (nums[mid] == target) {
            result1 = mid
            end = mid - 1  // keep searching left
        } else if (nums[mid] > target) {
            end = mid - 1
        } else {
            start = mid + 1
        }
    }

    // Last occurrence
    start = 0
    end = nums.size - 1
    while (start <= end) {
        val mid = (start + end) / 2
        if (nums[mid] == target) {
            result2 = mid
            start = mid + 1  // keep searching right
        } else if (nums[mid] > target) {
            end = mid - 1
        } else {
            start = mid + 1
        }
    }

    return intArrayOf(result1, result2)
}

fun findMin(nums: IntArray) : Int {
    var start = 0
    var end = nums.size - 1

    while (start < end) {
        val mid = (start + end) / 2

        if (nums[mid] > nums[end]) {
            start = mid + 1
        } else {
            end = mid
        }
    }

    return nums[start]
}

fun main() {
    val arr = intArrayOf(3, 4, 5, 1, 2)
    val result = findMin(arr)
    println(result)
}

fun findMin(nums: IntArray): Int {
    var start = 0
    var end = nums.size - 1

    while (start < end) {
        val mid = (start + end) / 2

        if (nums[mid] > nums[end]) {
            start = mid + 1
        } else {
            end = mid
        }
    }

    return nums[start]
}

package easy.blind75.binarysearch

/*
Input: nums = [4,5,6,7,0,1,2], target = 0
Output: 4
 */

fun main() {
    val arr = intArrayOf(4,5,6,7,0,1,2)
    val target = 0
    val result = search6(arr, target)
    println(result)
}

fun search6(nums: IntArray, target: Int): Int {
    var start = 0
    var end = nums.size - 1

    while (start <= end){
        val mid = (start + end) / 2

        if (nums[mid] == target) {
            return mid
        }

        // Left half is sorted
        if (nums[start] <= nums[mid]) {
            if (target >= nums[start] && target < nums[mid]) {
                end = mid - 1
            } else {
                start = mid + 1
            }
        }
        // Right half is sorted
        else {
            if (target > nums[mid] && target <= nums[end]) {
                start = mid + 1
            } else {
                end = mid - 1
            }
        }
    }

    return -1
}

fun binary(nums: IntArray, target: Int): Int {
    var start = 0
    var end = nums.size - 1

    while (start <= end){
        val midIndex = (start + end) / 2

        if (nums[midIndex] == target){
            return midIndex
        }
        else if (nums[midIndex] > target){
            end = midIndex - 1 // Fixed: was reversed
        }
        else{
            start = midIndex + 1 // Fixed: was reversed
        }
    }
    return -1
}

fun findFloor(arr: IntArray, x: Int): Int {
    var start = 0
    var end = arr.size - 1
    var resultIndex = -1

    while (start <= end) {
        val mid = start + (end - start) / 2

        if (arr[mid] == x) {
            resultIndex = mid
            // Keep going right to find last occurrence
            start = mid + 1
        } else if (arr[mid] < x) {
            resultIndex = mid // this could be a valid floor
            start = mid + 1
        } else {
            end = mid - 1
        }
    }

    return resultIndex
}
fun main() {
    val arr = intArrayOf(1, 2, 8, 10, 10, 12, 19)
    println(findFloor(arr, 5))  // Output: 1
    println(findFloor(arr, 11)) // Output: 4
    println(findFloor(arr, 0))  // Output: -1
}


package easy.blind75.binarysearch

fun main() {
    val arr = charArrayOf('c','f','j')  // ✅ Use single quotes for characters
    val x = 'a'                          // ✅ Target should also be a character
    val result = nextGreatestLetter(arr, x)
    println(result)
}

fun nextGreatestLetter(letters: CharArray, target: Char): Char {
    var start = 0
    var end = letters.size - 1

    while (start <= end) {
        val mid = start + (end - start) / 2
        if (letters[mid] <= target) {
            start = mid + 1
        } else {
            end = mid - 1
        }
    }

    return letters[start % letters.size] // ✅ handles circular condition
}
package easy.blind75.binarysearch

fun main() {
    val arr = charArrayOf('c', 'f', 'j')
    val x = 'a'
    val result = nextGreatestLetter(arr, x)
    println(result)
}

fun nextGreatestLetter(letters: CharArray, target: Char): Char {
    var start = 0
    var end = letters.size - 1
    var resultIndex = -1

    while (start <= end) {
        val midIndex = (start + end) / 2
        if (letters[midIndex] == target) {
            // We want the next greatest, so move right
            start = midIndex + 1
        } else if (letters[midIndex] < target) {
            start = midIndex + 1
        } else {
            resultIndex = midIndex
            end = midIndex - 1
        }
    }

    return if (resultIndex == -1) letters[0] else letters[resultIndex]
}

 */





