package questao204

// Maior de N números positivos (o maior começa em -1)
fun main() {
    print("Quantos números você quer digitar? ")
    val num = readln().toInt()
    var maior = -1.0
    for (i in 1..num) {
        print("Digite um número: ")
        val n = readln().toDouble()
        if (n > maior) {
            maior = n
        }
    }
    println("Este é o maior número que você digitou: $maior")
}
