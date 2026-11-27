package questao130

// Lucro de 45% se a compra for menor que R$ 20,00; senão 30%
fun main() {
    print("Digite o valor do produto: ")
    val valor = readln().toDouble()
    if (valor < 20) {
        println("Valor de venda: ${valor * 1.45}")
    } else {
        println("Valor de venda: ${valor * 1.3}")
    }
}
