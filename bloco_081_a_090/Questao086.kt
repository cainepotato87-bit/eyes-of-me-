package questao086

fun main() {
    print("Digite o número: ")
    val num = readln().toDouble()
    if (num > 0) {
        println("POSITIVO")
    } else {
        if (num < 0) {
            println("NEGATIVO")
        } else {
            println("NULO")
        }
    }
}
