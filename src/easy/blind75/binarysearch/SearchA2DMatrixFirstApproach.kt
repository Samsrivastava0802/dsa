package easy.blind75.binarysearch
// matrix 1st
fun main() {
    val twoDArray: Array<IntArray> = arrayOf(
        intArrayOf(1,3,5,7),
        intArrayOf(10,11,16,20),
        intArrayOf(23,30,34,60)
    )
    val target = 16
    println(searchMatrix(twoDArray,target))
}

fun searchMatrix(matrix: Array<IntArray>, target: Int): Boolean {
    val row = matrix.size
    val column = matrix[0].size
    for (i in 0 until row)
        for (j in 0 until column)
            if (matrix[i][j] == target) {
                return true
            }

    return false
}