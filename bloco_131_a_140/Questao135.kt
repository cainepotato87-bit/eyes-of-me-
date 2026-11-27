package questao135

// Não-eleitor (< 16), facultativo (16 a 17 e > 65), obrigatório (18 a 65)
fun main() {
    print("Digite a idade: ")
    val idade = readln().toInt()
    if (idade < 16) {
        println("Não eleitor")
    } else if (idade > 65 || idade < 18) {
        println("Eleitor facultativo")
    } else {
        println("Eleitor obrigatório")
    }
}
