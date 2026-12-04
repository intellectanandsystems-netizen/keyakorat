import com.sun.jdi.IntegerValue


fun main() {
    println("Enter Name")
    var nm: String? = readLine()

    println("Enter Age")
    var age:Int= Integer.valueOf(readLine())
    println("Hello User $nm \n Age is $age")
}