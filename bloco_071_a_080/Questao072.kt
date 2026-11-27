package questao072

fun main() {
    print("Entre com o depósito: ")
    val deposito = readln().toDouble()
    print("Entre com a taxa de juros (%): ")
    val taxa = readln().toDouble()
    val rendimento = deposito * taxa / 100
    val total = deposito + rendimento
    println("Rendimentos: $rendimento")
    println("Total: $total")
}
