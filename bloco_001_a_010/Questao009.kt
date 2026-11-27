package questao009

// Algoritmo 9: estratégia para o jogo da velha (if/else aninhados)
fun perguntar(msg: String): Boolean {
    print("$msg (s/n): ")
    return readln().trim().lowercase() == "s"
}

fun main() {
    if (!perguntar("Existe um quadrado livre?")) {
        println("Fim de jogo: não há jogadas possíveis")
        return
    }

    if (perguntar("O centro está livre?")) {
        println("Jogue no centro")
    } else if (perguntar("O adversário tem 2 quadrados em linha com o terceiro desocupado?")) {
        println("Jogue neste quadrado desocupado")
    } else if (perguntar("Há algum canto livre?")) {
        println("Jogue neste canto")
    } else {
        println("Jogue em qualquer quadrado livre")
    }
}
