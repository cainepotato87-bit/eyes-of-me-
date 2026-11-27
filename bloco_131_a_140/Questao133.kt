package questao133

// Peso ideal: homens (72.7 * h) - 58; mulheres (62.1 * h) - 44.7
fun main() {
    print("Entre com a altura: ")
    val h = readln().toDouble()
    print("Entre com o sexo (M/F): ")
    val sexo = readln().trim().lowercase()
    val peso = if (sexo == "m") 72.7 * h - 58 else 62.1 * h - 44.7
    println("seu peso ideal: $peso")
}
