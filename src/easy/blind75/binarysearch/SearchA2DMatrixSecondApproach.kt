package easy.blind75.binarysearch


//2ndmatrix
fun main() {
    val twoDArray: Array<IntArray> = arrayOf(
        intArrayOf(1,3,5,7),
        intArrayOf(10,11,16,20),
        intArrayOf(23,30,34,60)
    )
    val target = 16
    println(searchMatrix2(twoDArray,target))
}

fun searchMatrix2(matrix: Array<IntArray>, target: Int): Boolean {

    var row = 0
    var column = matrix[0].size - 1

    while (row < matrix.size && column >= 0){
        if (matrix[row][column] == target){
            return true
        }
        else if (matrix[row][column] > target){
            column--
        }
        else {
            row++
        }
    }
    return false
}