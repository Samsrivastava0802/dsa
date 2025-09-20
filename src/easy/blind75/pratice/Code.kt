package easy.blind75.pratice


fun main() {
    val a = mutableListOf<String>()
    val b: MutableList<MutableList<String>> = mutableListOf()
    val c: List<List<String>> = listOf()
    a.add("rrr")
//    a[0] = "pot"

    b.add(mutableListOf("lion"))
    b.add(mutableListOf("tiger","chair"))
    b.add(mutableListOf("hen","joket","parrot"))

    // get items
//    println(b[0][0])
//    println(b[1][0])
//    println(b[1][1])

    //
    for (i in b.indices){ //0..2

        for (j in b[i].indices) { // in 0..0
            println(b[i][j])
        }
    }
}
