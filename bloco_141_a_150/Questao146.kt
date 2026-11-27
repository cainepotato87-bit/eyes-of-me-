package questao146

// Consumo estimado = percurso / km por litro
// Pelo enunciado: A faz 8 km/l, B faz 9 km/l e C faz 12 km/l.
// (A solução impressa no livro usa 10 para o tipo B; segui o enunciado.)
fun main() {
    print("Digite o tipo de carro (A / B / C): ")
    val tipo = readln().trim().uppercase()
    print("Digite o percurso em km: ")
    val percurso = readln().toDouble()
    val kmPorLitro = when (tipo) {
        "A" -> 8.0
        "B" -> 9.0
        "C" -> 12.0
        else -> 0.0
    }
    if (kmPorLitro == 0.0) {
        println("Tipo de carro desconhecido")
    } else {
        println("Consumo estimado: ${percurso / kmPorLitro} litros")
    }
}
