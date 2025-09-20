package easy.blind75.pratice


fun main(){
    val strs = arrayOf("eat", "tea", "tan", "ate", "nat", "bat")
    println(groupAna(strs))
}

fun groupAna(strs: Array<String>): List<List<String>> {
    val answers = mutableListOf<List<String>>()
    val visitedArray = IntArray(strs.size)

    for (i in strs.indices) {
        if (visitedArray[i] == 1) continue

        val s = strs[i].toCharArray().sortedArray()
//        val hm1 = hashMapOf<Char, Int>()
//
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
        //list.add(strs[i])

        for (k in i + 1 until strs.size) {
            if (visitedArray[k] == 1) continue

            val t = strs[k].toCharArray().sortedArray()
//            val hm2 = hashMapOf<Char, Int>()
//
//            for (l in t.indices) {
//                if (hm2.containsKey(t[l])){
//                    hm2[t[l]] = hm2[t[l]]!! + 1
//                }
//                else{
//                    hm2[t[l]] = 1
//                }
//            }

//            if (hm1 == hm2) {
//                list.add(strs[k])
//                visitedArray[k] = 1
//            }
            if (String(s)  == String(t) ){
                list.add(strs[k])
                visitedArray[k] = 1
            }
        }
        list.add(strs[i])
        answers.add(list)
    }
    return answers
}