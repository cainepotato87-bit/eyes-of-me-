package questao039

fun main() {
    print("Entre com o primeiro número: ")
    val nota1 = readln().toDouble()
    print("Entre com o segundo número: ")
    val nota2 = readln().toDouble()
    val media = (nota1 + nota2) / 2
    println("Média: $media")
}
