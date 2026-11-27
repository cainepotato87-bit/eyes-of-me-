package questao187

// b elevado a n com laço (b >= 2 e n > 1, inteiros)
fun main() {
    print("Digite a base inteira (maior ou igual a 2): ")
    val base = readln().toInt()
    print("Digite o expoente inteiro (maior que 1): ")
    val expo = readln().toInt()
    if (base >= 2 && expo > 1) {
        var pot = 1L
        for (i in 1..expo) {
            pot *= base
        }
        println("potência: $pot")
    } else {
        println("Valores não satisfazem as condições")
    }
}
