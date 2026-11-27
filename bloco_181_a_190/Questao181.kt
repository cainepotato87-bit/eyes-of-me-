package questao181

// Imprime de 1 a 100 e acumula a soma em um acumulador
fun main() {
    var soma = 0
    for (i in 1..100) {
        soma += i
        print("$i ")
    }
    println("\nSomatório de 1 a 100: $soma")
}
