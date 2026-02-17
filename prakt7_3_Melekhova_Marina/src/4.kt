import kotlin.math.sqrt
fun main() {
    try {
        print("Введите значение а: ")
        var a: Double = readln().toDouble()
        print("Введите значение b: ")
        var b: Double = readln().toDouble()
        print("Введите значение c: ")
        var c: Double = readln().toDouble()
        if (a <= 0 || b <= 0 || c <= 0)
        {
            println("Числа должны быть больше 0")
            return
        }
        var p = (a+b+c)/2
        var S = sqrt(p*(p-a) * (p-b) * (p-c))
        var h = (2*S)/a

        println("Высота равна ${"%.2f".format(h)}")
    }
    catch (e: NumberFormatException)
    {
        println("Неверный формат данных")
    }
}