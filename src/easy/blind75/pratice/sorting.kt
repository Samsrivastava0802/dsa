package easy.blind75.pratice

fun main(){

    val s = "anagram"
    val t = "nagaram"
    val sortedArrayS = s.toCharArray().sortedArray()
    val sortedArrayT = t.toCharArray().sortedArray()
    println(String(sortedArrayS)  == String(sortedArrayT))
    //println(sortedArrayT)

}