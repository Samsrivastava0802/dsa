package easy.blind75.pratice
// merge1
// nums1 = [1,2]
// nums2 =[3]

fun main() {

}
fun merge(nums1: IntArray, m: Int, nums2: IntArray, n: Int): Unit {
    val data = mutableListOf<Int>()
    var i = 0
    var j = 0
    while (i < m && j < n){
       if (nums1[i] < nums2[j]){
           data.add(nums1[i])
           i++
       }
        else{
            data.add(nums2[j])
           j++
       }
    }
    while (j < n){
        data.add(nums2[j])
        j++
    }
    while (i < m){
        data.add(nums1[i])
        i++
    }
    for (k in data.indices){
        nums1[k] = data[k]
    }
}