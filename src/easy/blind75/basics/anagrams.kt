package easy.blind75.basics

import java.util.Arrays

fun main() {
   // val temp = "abc"
    val temp = "aabaabaa"
 //   val t = "bc"
    val t = "aaba"
    var count = 0
    for (i in temp.indices) {
        var d = ""
        for (j in i until temp.length) {
            d += temp[j]
            //
            if (d.length == t.length) {
                println("d.toCharArray = ${d.toCharArray().contentToString()}")
                println("d.toCharArray.sort = ${d.toCharArray().sorted()}")
//                d = d.toCharArray().sort()
               // println("d.toCharArray = ${d.toCharArray().contentToString()}")
                if (d.toCharArray().sorted() == t.toCharArray().sorted()) {
                    count++
                }
            }
            println(d)
        }
    }

    println(count)
}

fun anagrams(s: String, t: String): Boolean {
//    if (s.length != t.length) return false
//
//
//
//
//    for (i in temp. indices){
//        if (s)
//    }
    return true
}