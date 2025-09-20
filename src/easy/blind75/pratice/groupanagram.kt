package easy.blind75.pratice

fun main(){
    val strs = arrayOf("eat", "tea", "tan", "ate", "nat", "bat")
    println(groupAnagrams(strs))
}

fun getFrequency(a : String) : HashMap<Char, Int> {
    val frequency = hashMapOf<Char, Int>()
    for (d in a.indices){
        if (frequency.containsKey(a[d])){
            frequency[a[d]] =  frequency[a[d]]!! + 1
        }
        else{
            frequency[a[d]] = 1
        }
    }
    return frequency
}

fun groupAnagrams(strs: Array<String>): List<List<String>> {
    val answers = mutableListOf<List<String>>()
    val visitedArray = BooleanArray(strs.size)
    //   val strs = arrayOf("eat", "tea", "tan", "ate", "nat", "bat")
    //   val visitedArray = arrayOf(false,true,false,true,true,false)



    for (i in strs.indices) {
        if (visitedArray[i] ) continue

       // val s = strs[i].toCharArray()
        val hm1 = getFrequency(strs[i])
//        for (j in s.indices) {
//            if (hm1.containsKey(s[j])){
//                hm1[s[j]] = hm1[s[j]]!! + 1
//            }
//            else{
//                hm1[s[j]] = 1
//            }
//
//        }
        val list = mutableListOf<String>()
        for (k in i + 1 until strs.size) {
            if (visitedArray[k]) continue

            //val t = strs[k].toCharArray()
            val hm2 = getFrequency(strs[k])

//            for (l in t.indices) {
//                if (hm2.containsKey(t[l])){
//                    hm2[t[l]] = hm2[t[l]]!! + 1
//                }
//                else{
//                    hm2[t[l]] = 1
//                }
//            }

            if (hm1 == hm2) {
                list.add(strs[k])
                visitedArray[k] = true
            }
        }
        list.add(strs[i])
        answers.add(list)
    }
    return answers
}

