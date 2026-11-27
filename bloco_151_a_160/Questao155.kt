package questao155

// Começa com L ou D: dois primeiros caracteres + o último; senão, todos menos o primeiro
fun main() {
    print("Digite a palavra: ")
    val pal = readln().trim()
    val letra = pal.first().lowercaseChar()
    val nova = if (letra == 'l' || letra == 'd') {
        pal.take(2) + pal.last()
    } else {
        pal.drop(1)
    }
    println("palavra: $nova")
}
