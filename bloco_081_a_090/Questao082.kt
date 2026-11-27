package questao082

// Se o número for maior que 20, imprime a metade (sem criar variável extra)
fun main() {
    print("Digite o número: ")
    val numero = readln().toDouble()
    if (numero > 20) {
        println("metade: ${numero / 2}")
    }
}
