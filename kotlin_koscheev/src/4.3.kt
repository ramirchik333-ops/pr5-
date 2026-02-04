fun main()
{
    var a: Double
    var b: Double
    println("введите вес первого пакета: ")
    a = readln()!!.toDouble()
    println("введите вес второго пакета: ")
    b = readln()!!.toDouble()
    if(a>b)
    {
        println("$a больше $b")
    }
    else if(a<b) {
        println("$a меньше $b")
    }
    else
    {
        println("они равны")
    }
}