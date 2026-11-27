package questao008

// Algoritmo 8: jogo da forca
fun main() {
    print("Escolha a palavra: ")
    val palavra = readln().trim().lowercase()
    val lacunas = CharArray(palavra.length) { if (palavra[it] == ' ') ' ' else '_' }
    var erros = 0
    val maximoErros = 6

    while ('_' in lacunas && erros < maximoErros) {
        println(lacunas.joinToString(" "))
        print("Digite uma letra: ")
        val letra = readln().trim().lowercase().firstOrNull() ?: continue

        if (letra in palavra) {
            for (i in palavra.indices) {
                if (palavra[i] == letra) lacunas[i] = letra
            }
        } else {
            erros++
            println("Errou! Partes do corpo desenhadas: $erros de $maximoErros")
        }
    }

    if ('_' !in lacunas) {
        println("Parabéns! A palavra era: $palavra")
    } else {
        println("Enforcado! A palavra era: $palavra")
    }
}
