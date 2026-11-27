package questao149

// Lucro sobre o valor da compra: <10: 70%, <30: 50%, <50: 40%, demais: 30%
fun main() {
    print("Digite o nome do produto: ")
    val nome = readln()
    print("Digite o valor da compra: ")
    val compra = readln().toDouble()
    val venda = if (compra < 10) {
        compra * 1.7
    } else if (compra < 30) {
        compra * 1.5
    } else if (compra < 50) {
        compra * 1.4
    } else {
        compra * 1.3
    }
    println("$nome será vendido por R$ ${"%.2f".format(venda)}")
}
