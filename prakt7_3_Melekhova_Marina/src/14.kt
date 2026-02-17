fun main() {
    try {
        print("Введите 4х знач число: ")
        var a: Int = readln().toInt()
        if (a < 1000 || a > 9999)
        {
            println("Числа должны быть больше 0")
            return
        }
        val a1 = a.div(1000)
        val a2 = (a.div(100).mod(10))
        val a3 = (a.div(10).mod(10))
        val a4 = a.mod(10)

        val sum = a1+a2+a3+a4
        println("Сумма цирф равна: $sum")
    }
    catch (e: NumberFormatException)
    {
        println("Неверный формат данных")
    }
}