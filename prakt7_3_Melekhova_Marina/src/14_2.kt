import kotlin.math.sqrt

fun main() {
    try {
        print("Введите значение а: ")
        var a: Double = readln().toDouble()
        print("Введите значение b: ")
        var b: Double = readln().toDouble()
        print("Введите значение c: ")
        var c: Double = readln().toDouble()

        val d = b*b -4*a*c
        when
        {
            d > 0 ->{
                val x1 = (-b + sqrt(d) / (2*a))
                val x2 = (-b - sqrt(d) / (2*a))
                println("Уравнение имеет два корня: x1 = $x1, x2 = $x2")
            }
            d == 0.0 -> {
                val x12 = -b/(2*a)
                println("Уравнение имеет один корень: x1,2 = $x12")
            }
            else -> {
                val r = -b / (2*a)
                val i = sqrt(-d) / (2*a)
                println("Уравнение не имеет действительных корней. Комплексные корни: x1 = ${"%.2f".format(r)} + ${"%.2f".format(i)} i, x2 = ${"%.2f".format(r)} - ${"%.2f".format(i)} i")
            }
        }
    }
    catch (e: NumberFormatException)
    {
        println("Неверный формат данных")
    }
}