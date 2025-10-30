import java.sql.DriverManager.println

fun main() {
//    Calender2.getInstance().get2(5)
//    // Calender2 van = new Calender2();
//    val van = Calender2()
//    val van2 : Calender2 = Calender2()
//    val blo : Int = 0
//    val blo2 = 0
//    van2.get2(7)

    val a = intArrayOf(2,0,2,1,1,0)
    println(hi(a))
}



class Calender2 {
   companion object{
       fun getInstance() : Calender2{
           return Calender2()
       }
   }
    fun get2(int: Int){
        println(int.toString())
    }

}

fun hi(nums : IntArray){
    var hm = hashMapOf<Int,Int>()
    for(i in nums.indices ){
        if (hm.containsKey(nums[i])){
            hm[nums[i]] =   hm[nums[i]] ?: + 1
        }
        else{
            hm[nums[i]] = 1
        }

    }
    for (i in 0..2){
        var count = hm[i] ?: 0
        repeat(count){
           count++
        }
    }
}
