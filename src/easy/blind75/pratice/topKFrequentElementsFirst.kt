package easy.blind75.pratice

fun main() {
    val k = 3
    val nums = intArrayOf(1,1,1,2,2,3,9, 9, 9, 9, 9, 6,6,6,6)
    topKFrequent(nums, k)

}


fun topKFrequent(nums: IntArray, k: Int): IntArray {
    val hm = hashMapOf<Int,Int>()
    val result = IntArray(k)
    for (i in nums.indices){
        if (hm.containsKey(nums[i])){
            hm[nums[i]] = (hm[nums[i]] ?: 0) + 1
        }
        else{
            hm[nums[i]] = 1
        }
    }
    val sorted = hm.entries.sortedByDescending { it.value }
    for (i in 0 until k){
       // result[i] = sorted[i].key
        println(sorted[i].key)
    }
    return intArrayOf()
}