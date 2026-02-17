fun main() {
    try {
        print("Введите значение x: ")
        var x: Double = readln().toDouble()
        print("Введите значение y: ")
        var y: Double = readln().toDouble()
        print("Выберите по какому графику определить (1,2,3,4): " )
        var n:Int = readln().toInt()
        val res: Boolean = when (n) {
            1 -> ((x>=-3.0 && x<=1.0) && (y>=-1.0 && y<=1.0))
            2 -> ((x>=-1.0 && x<=1.0) && (y>=-2.0 && y<=2.0))
            3 -> ((x>=-1.0 && x<=1.0) && (y>=-1.0 && y<=2.0))
            4 -> ((x>=-2.0 && x<=1.0) && (y>=-2.0 && y<=1.0))
            else -> {
                println("Нету графика с таким номером")
                return
            }
        }
        if (res)
        {
            println("точка ($x,$y) принадлежит заштрихованной области")
        }
        else

        {
            println("точка ($x,$y) НЕ принадлежит заштрихованной области")
        }
    }
    catch (e: NumberFormatException)
    {
        println("Неверный формат данных")
    }
}