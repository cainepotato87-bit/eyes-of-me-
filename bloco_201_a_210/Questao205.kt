package questao205

// Maior de N números quaisquer: o primeiro número lido já é o maior inicial
fun main() {
    print("Quantos números você quer digitar? ")
    val num = readln().toInt()
    print("Digite um número: ")
    var maior = readln().toDouble()
    for (i in 1 until num) {
        print("Digite um número: ")
        val n = readln().toDouble()
        if (n > maior) {
            maior = n
        }
    }
    println("Maior número digitado: $maior")
}
