package questao206

// Maior e menor de N números quaisquer
fun main() {
    print("Quantos números você quer digitar? ")
    val quant = readln().toInt()
    print("Entre com um número: ")
    var num = readln().toDouble()
    var maior = num
    var menor = num
    for (i in 1 until quant) {
        print("Entre com um número: ")
        num = readln().toDouble()
        if (num > maior) {
            maior = num
        } else if (num < menor) {
            menor = num
        }
    }
    println("Maior: $maior")
    println("Menor: $menor")
}
