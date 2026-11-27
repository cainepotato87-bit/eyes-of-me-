package questao143

// Letra(s) central(is): tamanho ímpar -> vogal? ; tamanho par -> "rr" ou "ss"?
fun main() {
    print("Digite uma palavra: ")
    val pal = readln().trim().lowercase()
    val tam = pal.length
    if (tam % 2 == 0) {
        val centro = pal.substring(tam / 2 - 1, tam / 2 + 1)
        if (centro == "rr" || centro == "ss") {
            println("É rr OU ss")
        } else {
            println("NÃO É rr OU ss")
        }
    } else {
        val letra = pal[tam / 2]
        if (letra in "aeiou") {
            println("É VOGAL")
        } else {
            println("NÃO É VOGAL")
        }
    }
}
