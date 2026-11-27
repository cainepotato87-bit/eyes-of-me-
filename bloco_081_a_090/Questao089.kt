package questao089

// Peso em outro planeta: peso_planeta = (peso_terra / 10) * gravidade
// Usa "when", o equivalente do "escolha ... caso" do livro.
fun main() {
    println("Planetas que podem ser analisados:")
    println("1 Mercúrio")
    println("2 Vênus")
    println("3 Marte")
    println("4 Júpiter")
    println("5 Saturno")
    println("6 Urano")
    print("Escolha o planeta a ser analisado: ")
    val op = readln().toInt()
    print("Entre com um peso na Terra: ")
    val pTerra = readln().toDouble()

    when (op) {
        1 -> println("Seu peso em Mercúrio é: ${pTerra / 10 * 0.37}")
        2 -> println("Seu peso em Vênus é: ${pTerra / 10 * 0.88}")
        3 -> println("Seu peso em Marte é: ${pTerra / 10 * 0.38}")
        4 -> println("Seu peso em Júpiter é: ${pTerra / 10 * 2.64}")
        5 -> println("Seu peso em Saturno é: ${pTerra / 10 * 1.15}")
        6 -> println("Seu peso em Urano é: ${pTerra / 10 * 1.17}")
        else -> println("Este planeta não pode ser analisado")
    }
}
