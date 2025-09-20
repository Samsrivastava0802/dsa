package easy.blind75.pratice


 fun main(){
    val arr = intArrayOf(1, 2, 4, 3, 9, 7)
    println(duplicates(arr))
}

fun duplicates(nums : IntArray) : Boolean {
   for(i in nums.indices){
       for (j in  i+ 1 until nums.size){
           if(nums[i] == nums[j]){
                return true
           }
       }
   }
    return  false
}