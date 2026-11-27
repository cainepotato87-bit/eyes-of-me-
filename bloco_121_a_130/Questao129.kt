package questao129

// Desconto do INSS por faixa salarial
fun main() {
    print("Digite o salário: ")
    val salario = readln().toDouble()
    val desconto = if (salario <= 600) {
        0.0
    } else if (salario <= 1200) {
        salario * 0.20
    } else if (salario <= 2000) {
        salario * 0.25
    } else {
        salario * 0.30
    }
    println("desconto: $desconto")
}
