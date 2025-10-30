package easy.blind75.pratice
//medians
fun main() {
    val a = intArrayOf(1,3)
    val b = intArrayOf(2)
    println(findMedianSortedArrays(a, b))
}

fun findMedianSortedArrays(nums1: IntArray, nums2: IntArray): Double {

    val list = mutableListOf<Double>()
    var answer : Double = 0.0
    var n : Int

    for (i in nums1.indices){
        list.add(nums1[i].toDouble())
    }

    for (j in nums2.indices){
        list.add(nums2[j].toDouble())
    }
    list.sort()
    n = list.size
    when{
        list.size % 2 == 0 -> {
            val a = n/2
            val b = (n/2)-1
            answer = (list[a]+list[b])/2
        }
        else -> {
            val a = n/2
            answer = list[a]
        }

    }
    return answer
}