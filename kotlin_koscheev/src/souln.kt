fun main()
{
    var a: Double
    var b: Double
    println("введите первоче число: ")
    a = readln()!!.toDouble()
    println("введите второе число: ")
    b = readln()!!.toDouble()
    if(a>b)
    {
        println("$a больше $b")
        a++
    }
    else if(a<b)
    {
        println("$a меньше $b")
        b++
    }
    else if(a==b)
    {
      a=Math.pow(a,3.0)
    }
    else
    {
        println("они равны")
    }

}