fun main()
{
    println("введите возраст")
    var year = readln()!!.toInt()
    if(year == null || year <0 || year >100)
    {
        println("ошибка")
        return
    }
    when(year)
    {
       in 0..2 -> println("младенец")
       in 3..7 -> println("детсадовец")
       in 7..16 -> println("школьник")
       in 17..20 ->println("студент")
       in 21..50 ->println("взрослый")
       in 51..100 ->println("старик")
    }
}