package questao119

// Mesma ordenação, mas imprime de trás para frente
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
    println("Ordem decrescente: $c $b $a")
}
