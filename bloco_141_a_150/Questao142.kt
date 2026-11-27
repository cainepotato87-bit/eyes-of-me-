package questao142

// Mostra os pontos em ordem decrescente; soma > 100 imprime a média, senão desclassificada
fun main() {
    print("Pontos do primeiro jogador: ")
    var p1 = readln().toInt()
    print("Pontos do segundo jogador: ")
    var p2 = readln().toInt()
    print("Pontos do terceiro jogador: ")
    var p3 = readln().toInt()

    var aux: Int
    if (p1 > p2) { aux = p1; p1 = p2; p2 = aux }
    if (p1 > p3) { aux = p1; p1 = p3; p3 = aux }
    if (p2 > p3) { aux = p2; p2 = p3; p3 = aux }
    // agora p1 <= p2 <= p3; imprime do maior para o menor
    println("pontos: $p3, $p2, $p1")

    val soma = p1 + p2 + p3
    if (soma > 100) {
        println("Média = ${"%.2f".format(soma / 3.0)}")
    } else {
        println("Equipe desclassificada!")
    }
}
