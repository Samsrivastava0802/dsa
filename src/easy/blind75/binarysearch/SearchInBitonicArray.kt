package easy.blind75.binarysearch


fun main() {
    //val arr = intArrayOf(5, 6, 7, 8, 9, 10, 3, 2, 1)
    val arr = intArrayOf(3, 9, 10, 20, 17, 5, 1)
    val target = 20
    val result = solve(arr, target)
    println(result)
}


fun solve(arr: IntArray, x: Int): Int {
    var peakElement = -1
    var start = 0
    var end = arr.size - 1

    while (start <= end) {
        val mid = (start + end) / 2
        if (arr[mid] == x)
            return mid
        if (arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) {
            peakElement = mid
            break
        }
        else if (arr[mid - 1] > arr[mid]) {
            end = mid - 1
        } else {
            start = mid + 1
        }
    }

    val a = inAscending(nums = arr, start = 0, end = peakElement, target = x)
    val b = inDescending(nums = arr, start = peakElement + 1, end = arr.size - 1, target = x)

    return if (a != -1) a
    else if (b != -1) b
    else -1
}

fun inAscending(nums: IntArray, start: Int, end: Int, target: Int): Int {
    var s = start
    var e = end
    val t = target

    while (s <= e) {
        val mid = (s + e) / 2
        if (nums[mid] == t)
            return mid
        else if (nums[mid] > target)
            e = mid - 1
        else s = mid + 1
    }
    return -1
}

fun inDescending(nums: IntArray, start: Int, end: Int, target: Int): Int {
    var s = start
    var e = end
    while (s <= e) {
        val mid = (s + e) / 2
        if (nums[mid] == target) return mid
        else if (nums[mid] > target) s = mid + 1
        else e = mid - 1
    }
    return -1
}

