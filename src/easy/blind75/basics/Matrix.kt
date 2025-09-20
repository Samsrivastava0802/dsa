package easy.blind75.basics

import java.util.Arrays

/*
Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
Output: true
 */

fun main() {
    /*
    val nums = intArrayOf(1, 2, 3, 4, 5)
    val target = 3
    var flag = false
    println(nums[0])
    for (i in nums.indices) {
     //  println(nums[i])
        if (nums[i] == target) {
            flag = true
            println("Yes")
            break
        }
    }
    if (!flag) println("No")
     */
    //   [1,2,3,4,5] intArray
    /*
       [
              column = 0 ,  column  = 1
       row = 0  [1       ,            2],
       row = 1  [3       ,            4],
       row = 2  [5       ,            6]
        ]

     */
    var twoDArray: Array<IntArray> = arrayOf(
        intArrayOf(1, 2, 3, 4, 5),
        intArrayOf(6, 7, 8, 9, 10)
    )
    val row = twoDArray.size
    val column = twoDArray[0].size
    var target = 10
 //   println(twoDArray.contentDeepToString())
//    println("no of row = ${twoDArray.size} ")
//    println("no of column = ${twoDArray[0].size} ")
//      println(twoDArray[0][0])
//      println(twoDArray[0][3])
//      println(twoDArray[1][2])
//      println(twoDArray[1][4])

    for (i in 0 until row) {
        for (j in 0 until column) {
          //  print("${twoDArray[i][j]} ")
            if (twoDArray[i][j] == target) {
                println("Yes")
            }
        }
        println()
    }
}