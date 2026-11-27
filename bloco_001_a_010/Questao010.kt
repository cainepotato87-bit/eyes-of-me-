package questao010

// Algoritmo 10: leão, cabra e grama.
// Regra: o leão nunca fica sozinho com a cabra, nem a cabra sozinha com a grama.
// O programa executa a sequência clássica e confere a regra a cada passo.
fun main() {
    val margemInicial = mutableSetOf("leão", "cabra", "grama")
    val margemFinal = mutableSetOf<String>()

    fun seguro(margem: Set<String>): Boolean =
        !("leão" in margem && "cabra" in margem) && !("cabra" in margem && "grama" in margem)

    // Cada passo: o que atravessa (null = barqueiro volta vazio) e o sentido.
    val passos = listOf(
        "cabra" to true,
        null to false,
        "leão" to true,
        "cabra" to false,
        "grama" to true,
        null to false,
        "cabra" to true
    )

    for ((i, passo) in passos.withIndex()) {
        val (item, indo) = passo
        val origem = if (indo) margemInicial else margemFinal
        val destino = if (indo) margemFinal else margemInicial
        if (item != null) {
            origem.remove(item)
            destino.add(item)
        }
        val acao = if (item == null) "volta sozinho" else if (indo) "leva $item" else "volta com $item"
        // a margem que o barqueiro deixou para trás precisa estar segura
        val deixada = origem
        println("${i + 1} - $acao | seguro: ${seguro(deixada)}")
    }
    println("Margem final: $margemFinal")
}
