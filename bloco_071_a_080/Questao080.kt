package questao080

// Em Kotlin, Int / Int é divisão inteira; por isso usamos 3.0 para dividir como número real.
fun main() {
    print("Digite a quantidade de fitas: ")
    val quant = readln().toInt()
    print("Digite o valor do aluguel: ")
    val valAluguel = readln().toDouble()

    val alugadasPorMes = quant / 3.0
    val fatAnual = alugadasPorMes * valAluguel * 12
    println("Faturamento anual: $fatAnual")

    val multas = valAluguel * 0.1 * alugadasPorMes / 10
    println("Multas mensais: $multas")

    val quantFinal = quant - quant * 0.02 + quant / 10.0
    println("Quantidade de fitas no final do ano: $quantFinal")
}
