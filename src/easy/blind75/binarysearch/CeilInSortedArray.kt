package easy.blind75.binarysearch

/*
Input: arr[] = [1, 2, 8, 10, 11, 12, 19], x = 5
Output: 2
 */

fun main() {
    val arr = intArrayOf(1, 2, 8, 10, 11, 12, 19)
    val x = 5
    val result = findCeil(arr, x)
    println(result)
}

fun findCeil(arr: IntArray, x : Int) : Int{

    var start = 0
    var end = arr.size - 1
    var result = -1
    while (start <= end){
        var midIndex = (start + end)/2
        if (arr[midIndex] == x){
          result = midIndex
          end = midIndex - 1
        }
        else if(arr[midIndex] < x){
            start = midIndex + 1
        }
        else{
            result = midIndex
            end = midIndex - 1
        }
    }
    return result
}