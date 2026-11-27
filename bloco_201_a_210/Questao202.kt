package questao202

// Múltiplos de 3 e de 5 ao mesmo tempo = múltiplos de 15
fun main() {
    print("Entre com um número maior ou igual a 15: ")
    val num = readln().toInt()
    if (num >= 15) {
        for (i in 15..num step 15) {
            print("$i ")
        }
        println()
    } else {
        println("NÃO EXISTE")
    }
}
