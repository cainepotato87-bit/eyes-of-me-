package questao118

// Ordem crescente com trocas: a fica com o menor, b com o do meio, c com o maior
fun main() {
    print("Digite o 1º número: ")
    var a = readln().toDouble()
    print("Digite o 2º número: ")
    var b = readln().toDouble()
    print("Digite o 3º número: ")
    var c = readln().toDouble()
    var aux: Double
    if (a > b) { aux = a; a = b; b = aux }
    if (a > c) { aux = a; a = c; c = aux }
    if (b > c) { aux = b; b = c; c = aux }
    println("Ordem crescente: $a $b $c")
}
