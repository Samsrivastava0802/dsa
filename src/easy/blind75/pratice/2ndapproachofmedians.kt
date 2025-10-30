package easy.blind75.pratice

fun findMedianSortedArrays2(nums1: IntArray, nums2: IntArray): Double {
    val data = mutableListOf<Double>()
    var i = 0
    var j = 0
    var n : Int
    var answer : Double = 0.0
    while (i < nums1.size && j < nums2.size){
        if (nums1[i] < nums2[j]){
            data.add(nums1[i].toDouble())
            i++
        }
        else{
            data.add(nums2[j].toDouble())
            j++
        }
    }
    while (j< nums2.size){
        data.add(nums2[j].toDouble())
        j++
    }
    while (i< nums1.size){
        data.add(nums1[i].toDouble())
        i++
    }
    n = data.size
    when{
        data.size % 2 == 0 -> {
            val a = n/2
            val b = (n/2)-1
            answer = (data[a]+data[b])/2
        }
        else -> {
            val a = n/2
            answer = data[a]
        }

    }
    return answer
}