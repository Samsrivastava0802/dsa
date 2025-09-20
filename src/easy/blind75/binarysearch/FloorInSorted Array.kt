package easy.blind75.binarysearch

/*
nput: arr[] = [1, 2, 8, 10, 10, 12, 19],
x = 5
Output: 1
 */

fun main() {
   // val arr = intArrayOf(1, 2, 8, 10, 10, 12, 19)
    val arr = intArrayOf(3 ,3, 4, 5, 6, 6, 8)
    val x = 4
    val result = findFloor(arr, x)
    println(result)
}

fun findFloor(arr: IntArray, x : Int) : Int{

    var start = 0
    var end = arr.size - 1
    var result = -1
    while (start <= end) {
        var midIndex = (start + end) / 2

        if (arr[midIndex] == x){
            result = midIndex
            start = midIndex + 1
        }

        else if(arr[midIndex] < x){
           result = midIndex
            start = midIndex + 1
        }

        else {
            end = midIndex - 1
        }
    }
    return result
}