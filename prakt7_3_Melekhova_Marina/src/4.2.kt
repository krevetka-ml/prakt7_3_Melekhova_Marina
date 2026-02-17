import kotlin.math.min
import kotlin.math.max
fun main() {
    try {
        print("Введите значение x: ")
        var x: Double = readln().toDouble()
        print("Введите значение y: ")
        var y: Double = readln().toDouble()
        print("Введите значение z: ")
        var z: Double = readln().toDouble()
        var U = when
        {
            y<0 ->  min(z,max(x,y))
            else -> max(z,min(x,y))
        }
        println("Высота равна ${"%.2f".format(U)}")
    }
    catch (e: NumberFormatException)
    {
        println("Неверный формат данных")
    }
}