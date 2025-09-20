package easy.blind75.slidingwindow

fun main() {
    val temp = intArrayOf(1,2,3)
    val temp2 = "Oil"
    for (i in temp2.indices){
        var a = ""
        for (j in i until temp2.length){
            a += temp2[j]
            print(a)
            println()
        }
    }
}

fun findSubArray(nums : IntArray){

}