package questao139

// Tem segundo turno se o município tem mais de 20.000 eleitores aptos
// e o mais votado não passou de 50% dos votos.
fun main() {
    print("Digite o nome do município: ")
    val nome = readln()
    print("Número de eleitores aptos: ")
    val ne = readln().toInt()
    print("Número de votos do candidato mais votado: ")
    val votos = readln().toInt()
    if (ne > 20000 && votos <= ne / 2) {
        println("$nome terá segundo turno")
    } else {
        println("$nome não terá segundo turno")
    }
}
