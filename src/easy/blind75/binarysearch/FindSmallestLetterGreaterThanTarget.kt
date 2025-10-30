package easy.blind75.binarysearch
// letter
fun main() {
    val arr = charArrayOf('x','x','y','y')
    val x = 'z'
    val result = nextGreatestLetter(arr, x)
    println(result)
}

fun nextGreatestLetter(letters: CharArray, target: Char): Char {
    var start = 0
    var end = letters.size - 1
    var result = letters[0]

    while (start <= end){
        var midIndex = (start + end)/2
        if (letters[midIndex] == target){
            start = midIndex + 1
        }
        else if(letters[midIndex] < target){
            start = midIndex + 1
        }
        else{
            result = letters[midIndex]
            end = midIndex - 1
        }
    }
    return result
}