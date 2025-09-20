package easy.blind75.pratice


fun main() {
    val arr = intArrayOf(2, 7, 11, 15)
    val target = 30
    twoSumProblem(arr, target)

}

fun twoSumProblem(nums : IntArray, target : Int) :IntArray{
    for(i in nums.indices){
        val a = nums[i]
        for (j in i + 1 until nums.size){
            val b = nums[j]
            if (a + b == target){
                return intArrayOf(i, j)
            }
        }
    }
    return intArrayOf()

}

//find two numbers in the array whose sum is equal to the target, and then return their indices.