package questao196

// Soma dos múltiplos de 5 no intervalo aberto entre 1 e num
fun main() {
    print("Digite um número maior que zero: ")
    val num = readln().toInt()
    var soma = 0
    for (i in 5 until num step 5) {
        soma += i
    }
    println("Soma dos múltiplos de 5: $soma")
}
