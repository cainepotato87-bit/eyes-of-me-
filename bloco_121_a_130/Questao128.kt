package questao128

// Verbo no infinitivo: termina em "r"; a letra antes do "r" define a conjugação.
fun main() {
    print("Digite o verbo: ")
    val verbo = readln().trim().lowercase()
    if (verbo.length >= 3 && verbo.last() == 'r') {
        val letra = verbo[verbo.length - 2]
        if (letra == 'a') {
            println("1ª conjugação")
        } else if (letra == 'e' || letra == 'o') {
            println("2ª conjugação")
        } else if (letra == 'i') {
            println("3ª conjugação")
        } else {
            println("não existe verbo com essa terminação")
        }
    } else {
        println("não é um verbo no infinitivo")
    }
}
