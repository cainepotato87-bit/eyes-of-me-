package questao154

// Mês de renovação do emplacamento pelo último dígito da placa
fun main() {
    print("Digite a placa: ")
    val placa = readln().trim()
    val mes = when (placa.last()) {
        '1' -> "janeiro"
        '2' -> "fevereiro"
        '3' -> "março"
        '4' -> "abril"
        '5' -> "maio"
        '6' -> "junho"
        '7' -> "julho"
        '8' -> "agosto"
        '9' -> "setembro"
        '0' -> "outubro"
        else -> "opção inválida"
    }
    println(mes)
}
