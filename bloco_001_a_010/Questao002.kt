package questao002

// Algoritmo 2: mascar um chiclete
fun main() {
    val passos = listOf(
        "pegar o chiclete",
        "retirar o papel",
        "mastigar",
        "jogar o papel no lixo"
    )
    for ((i, passo) in passos.withIndex()) {
        println("${i + 1} - $passo")
    }
}
