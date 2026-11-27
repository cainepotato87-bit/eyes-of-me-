package questao003

// Algoritmo 3: trocar lâmpadas (condicionais sem else)
fun perguntar(msg: String): Boolean {
    print("$msg (s/n): ")
    return readln().trim().lowercase() == "s"
}

fun main() {
    val foraDeAlcance = perguntar("A lâmpada está fora de alcance?")
    val quente = perguntar("A lâmpada está quente?")

    var passo = 1
    if (foraDeAlcance) println("${passo++} - pegar a escada")
    println("${passo++} - pegar a lâmpada")
    if (quente) println("${passo++} - pegar pano")
    println("${passo++} - tirar lâmpada queimada")
    println("$passo - colocar lâmpada boa")
}
