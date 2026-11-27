package questao064

// F = (9 * C + 160) / 5
fun main() {
    print("Digite a temperatura em graus centígrados: ")
    val c = readln().toDouble()
    val f = (9 * c + 160) / 5
    println("A temperatura em graus Fahrenheit é = $f")
}
