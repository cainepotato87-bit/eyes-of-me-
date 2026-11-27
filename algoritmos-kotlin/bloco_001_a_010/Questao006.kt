package questao006

// Algoritmo 6: descascar batatas (laço while)
fun main() {
    print("Quantas batatas há? ")
    var batatas = readln().toInt()

    println("1 - pegar faca, bacia e batatas")
    println("2 - colocar água na bacia")
    while (batatas > 0) {
        batatas--
        println("3 - descascar uma batata (restam $batatas)")
    }
}
