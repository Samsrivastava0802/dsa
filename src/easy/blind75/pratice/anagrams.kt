package easy.blind75.pratice

fun main() {
    val s = "anagram"
    val t = "nagaram"
    println(isAnagram(s, t));
}
 fun isAnagram(s: String, t: String): Boolean {
    if (s.length != t.length) return false

     val firstArray = s.toCharArray()
     val secondArray = t.toCharArray()

     val a = hashMapOf<Char, Int>()
    val b = hashMapOf<Char,Int>()

    for (i in s.indices){
        if (a.containsKey(firstArray[i])){
           a[firstArray[i]] = a[firstArray[i]] !!  + 1
        }
        else{
            a[firstArray[i]] = 1
        }
    }

     for (j in secondArray.indices){
        if (b.containsKey(secondArray[j])){
            b[secondArray[j]] = b[secondArray[j]] ?: + 1
        }
        else{
            b[secondArray[j]] = 1
        }
    }
   if (a == b){
       return true
   }
    return false
}
