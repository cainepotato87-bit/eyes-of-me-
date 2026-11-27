package questao063

fun main() {
    print("Número de aulas dadas no mês: ")
    val na = readln().toInt()
    print("Valor da hora-aula: ")
    val vha = readln().toDouble()
    print("Percentual de desconto do INSS: ")
    val pd = readln().toDouble()
    val salarioBruto = na * vha
    val desconto = pd / 100 * salarioBruto
    val salarioLiquido = salarioBruto - desconto
    println("Salário líquido: $salarioLiquido")
}
