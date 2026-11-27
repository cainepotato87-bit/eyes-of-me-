package questao098

// A prestação não pode ultrapassar 30% do salário bruto
fun main() {
    print("Digite o salário bruto: ")
    val sb = readln().toDouble()
    print("Digite o valor da prestação: ")
    val vp = readln().toDouble()
    if (vp <= 0.3 * sb) {
        println("empréstimo concedido")
    } else {
        println("empréstimo negado")
    }
}
