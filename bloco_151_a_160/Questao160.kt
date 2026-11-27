package questao160

// Função definida por partes
fun main() {
    print("Digite o valor de x: ")
    val x = readln().toDouble()
    val y = if (x <= 1) {
        1.0
    } else if (x <= 2) {
        2.0
    } else if (x <= 3) {
        x * x
    } else {
        x * x * x
    }
    println("valor de f(x): $y")
}
