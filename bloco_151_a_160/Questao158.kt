package questao158

// f(x) = 8 / (2 - x), definida para x diferente de 2
fun main() {
    print("Digite o valor de x: ")
    val x = readln().toDouble()
    if (x != 2.0) {
        println("f(x) = ${8 / (2 - x)}")
    } else {
        println("NÃO PODE SER FEITA")
    }
}
