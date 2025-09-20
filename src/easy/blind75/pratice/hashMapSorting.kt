package easy.blind75.pratice

import java.util.*


fun main() {
    val k = 2
    println(hello(k))

}

fun hello(k: Int) {
    val result = IntArray(k)
    val answer = mutableListOf<Int>()
    result.sortedDescending()
    val hashMap = hashMapOf(
        1 to 3,
        8 to 8,
        7 to 12,
        9 to 5,
    )
    println(hashMap)

    val sorted = hashMap.entries.sortedByDescending { it.value }
    println(sorted)
    for (i in 0 until k) {
         //answer.add(sorted[i].key)
        result[i] = sorted[i].key
    }

    println(Arrays.toString(result))
}

fun elements(nums : IntArray, k : Int){
    val visited = IntArray(nums.size - 1)
   val hm =  hashMapOf<Int,Int>()
       for (i in nums.indices){
           if (hm.containsKey(nums[i])){
               hm[nums[i]] = (hm[nums[i]] ?: 0) + 1
           }
           else{
               hm[nums[i]] = 1
           }
       }
   val s = hm.entries
  for(i in s.indices){

  }
    for (i in visited.size -1 downTo 0){
    }

}




