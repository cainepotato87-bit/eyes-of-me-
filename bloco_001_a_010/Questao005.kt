package questao005

// Algoritmo 5: fazer um bolo simples (dois condicionais)
fun perguntar(msg: String): Boolean {
    print("$msg (s/n): ")
    return readln().trim().lowercase() == "s"
}

fun main() {
    val roupaBranca = perguntar("Está de roupa branca?")
    val temBatedeira = perguntar("Tem batedeira?")

    println("1 - pegar os ingredientes")
    if (roupaBranca) println("2 - colocar avental")
    if (temBatedeira) {
        println("3 - bater os ingredientes na batedeira")
    } else {
        println("3 - bater os ingredientes à mão")
    }
    println("4 - colocar a massa na forma")
    println("5 - colocar a forma no forno")
    println("6 - aguardar o tempo necessário")
    println("7 - retirar o bolo")
}
