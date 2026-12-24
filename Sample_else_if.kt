fun main()
{
    println("Enter 3 Nos ")
    val x:Int= Integer.valueOf(readLine());
    val y:Int= Integer.valueOf(readLine());
    val z:Int= Integer.valueOf(readLine());
//readLine().toFloat()
    if (x>y && x>z)
        println("Max is ${x}")
    else if (y>z)
        println("Max is ${y}")
    else
        println("Max is ${z}")
}