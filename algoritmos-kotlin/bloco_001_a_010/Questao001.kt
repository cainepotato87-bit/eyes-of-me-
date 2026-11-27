package questao001

// Algoritmo 1: fritar um ovo (sequência de passos)
fun main() {
    val passos = listOf(
        "pegar frigideira, ovo, óleo e sal",
        "colocar óleo na frigideira",
        "acender o fogo",
        "colocar a frigideira no fogo",
        "esperar o óleo esquentar",
        "colocar o ovo",
        "retirar quando pronto"
    )
    for ((i, passo) in passos.withIndex()) {
        println("${i + 1} - $passo")
    }
}
