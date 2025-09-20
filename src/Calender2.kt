import java.sql.DriverManager.println

fun main() {
    Calender2.getInstance().get2(5)
    // Calender2 van = new Calender2();
    val van = Calender2()
    val van2 : Calender2 = Calender2()
    val blo : Int = 0
    val blo2 = 0
    van2.get2(7)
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