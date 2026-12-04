//import com.sun.jdi.IntegerValue

fun main()
{

    println("Enter 2 Nos ");
    val x:Int= Integer.valueOf(readLine());
    val y:Int= Integer.valueOf(readLine());
    x=x+5;
    if (x>y)
        println("Max is ${x}")
    else
        println("Max is ${y}")


}
