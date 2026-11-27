package questao138

// Mês correspondente ao número (1 a 12) usando "when" (equivalente ao "escolha")
fun main() {
    print("Digite um número de 1 a 12: ")
    val num = readln().toInt()
    val mes = when (num) {
        1 -> "janeiro"
        2 -> "fevereiro"
        3 -> "março"
        4 -> "abril"
        5 -> "maio"
        6 -> "junho"
        7 -> "julho"
        8 -> "agosto"
        9 -> "setembro"
        10 -> "outubro"
        11 -> "novembro"
        12 -> "dezembro"
        else -> "não existe mês correspondente a este número"
    }
    println(mes)
}
