fun main()
{
    println("введите трехзначное число")
    var number = readLine()!!.toInt()
    if(number == null || number !in 100..999)
    {
        println("ошибка")
        return
    }
    var dig1 = number/100
    var dig2= (number/10)%10
    var dig3 = number%10
    var product = dig1*dig2*dig3
    println("введите число: ")
    var x = readLine()!!.toInt()
    if(x == null)
    {
        println("ошибка")
        return
    }
    var result = product ==x
    println("трехзначное число : $number")
    println("цифры: $dig1, $dig2, $dig3")
    println("произведение цифр: $product")
    println("число х: $x")
    println("произведение цифр равно х? - $result")
    println(if(result) "да" else "нет")
}