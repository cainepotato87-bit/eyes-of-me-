package questao034

fun main() {
    print("Entre com um número: ")
    val numero = readln().toInt()
    val ant = numero - 1
    val suc = numero + 1
    println("O sucessor é $suc e o antecessor é $ant")
}
