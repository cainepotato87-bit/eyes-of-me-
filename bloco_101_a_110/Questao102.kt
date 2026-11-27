package questao102

fun main() {
    print("Digite o número: ")
    val numero = readln().toDouble()
    if (numero > 20) {
        println("maior que 20")
    } else if (numero < 20) {
        println("menor que 20")
    } else {
        println("igual a 20")
    }
}
