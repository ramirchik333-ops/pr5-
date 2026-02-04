fun main()
{
 println("введите число от 0 до 9")
 var dig = readln()!!.toInt()
 if(dig == null || dig !in 0..9)
 {
     println("ошибка")
     return
 }
    var result = when (dig)
    {
        0 ->"ноль"
        1 -> "один"
        2 -> "два"
        3 ->"три"
        4->"четыре"
        5 ->"пять"
        6 -> "шесть"
        7 -> "семь"
        8 -> "восемь"
        9 -> "девять"
        else ->"неизвестно"
    }
    println(result)
}