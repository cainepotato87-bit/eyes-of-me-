package questao148

// Preço da passagem por região e tipo (ida ou ida e volta)
// Obs.: a tabela do livro diz R$ 900,00 para ida e volta no Norte; a solução impressa usa 950.
fun main() {
    print("1-Região Norte 2-Região Nordeste 3-Região Centro-Oeste 4-Região Sul: ")
    val op = readln().toInt()
    print("1-Ida 2-Ida e volta: ")
    val iv = readln().toInt()

    val (ida, idaVolta) = when (op) {
        1 -> 500 to 900
        2 -> 350 to 650
        3 -> 350 to 600
        4 -> 300 to 550
        else -> 0 to 0
    }
    if (ida == 0) {
        println("Opção inexistente")
    } else if (iv == 1) {
        println("O valor da passagem de ida é R$ $ida,00")
    } else {
        println("O valor da passagem de ida e volta é R$ $idaVolta,00")
    }
}
