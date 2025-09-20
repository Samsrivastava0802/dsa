package easy.blind75.pratice

fun main(){
    val arr = intArrayOf(1,2,3,2,1)
    println(findDuplicates(arr))

}

fun findDuplicates(nums : IntArray) : Boolean{
    val a = hashMapOf<Int, Int>()
    for (i in nums.indices){
        if (a.containsKey(nums[i])){
            return true
        }
        else {
            a[nums[i]] = 1
        }
    }
    return false
}