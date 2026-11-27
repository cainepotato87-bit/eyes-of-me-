package questao207

// Produto por somas sucessivas
fun main() {
    print("Entre com o multiplicando: ")
    val num1 = readln().toInt()
    print("Entre com o multiplicador: ")
    val num2 = readln().toInt()
    var soma = 0
    for (i in 1..num2) {
        soma += num1
    }
    println("Produto: $soma")
}
