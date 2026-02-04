fun main()
{
    println("введите значени: ")
    var x = readLine()!!.toDouble()
    if(x==null)
    {
        println("ошибка")
        return
    }
    val result = when
    {
        x>3 -> -3*x+9
        else -> Math.pow(x, 3.0)/Math.pow(x,2.0)-8
    }
    println("f($x) = $result")
}