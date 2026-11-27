package questao203

// Lê a quantidade e depois imprime o triplo de cada número
fun main() {
    print("Quantos números você quer digitar? ")
    val num = readln().toInt()
    for (i in 1..num) {
        print("Digite o ${i}º número de $num: ")
        val n = readln().toDouble()
        println(n * 3)
    }
}
