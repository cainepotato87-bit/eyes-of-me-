package questao074

fun main() {
    print("Entre com o salário mínimo: ")
    val salMin = readln().toDouble()
    print("Entre com o salário da pessoa: ")
    val salPessoa = readln().toDouble()
    val num = salPessoa / salMin
    println("A pessoa ganha $num salários mínimos")
}
