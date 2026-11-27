package questao189

// Tabela Fahrenheit -> Celsius: C = 5 * (F - 32) / 9
fun main() {
    print("Entre com a temperatura maior em Fahrenheit: ")
    val f1 = readln().toInt()
    print("Entre com a temperatura menor em Fahrenheit: ")
    val f2 = readln().toInt()
    print("Entre com o decremento: ")
    val dec = readln().toInt()

    println("Fahrenheit\tCelsius")
    var t = f1
    while (t >= f2) {
        val c = 5.0 * (t - 32) / 9
        println("$t\t\t${"%.1f".format(c)}")
        t -= dec
    }
}
