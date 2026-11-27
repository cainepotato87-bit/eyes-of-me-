package questao141

// Ordena três finalistas (nome e pontos) do maior para o menor com trocas
fun main() {
    print("Digite o 1º nome: ")
    var n1 = readln()
    print("Digite os pontos: ")
    var p1 = readln().toInt()
    print("Digite o 2º nome: ")
    var n2 = readln()
    print("Digite os pontos: ")
    var p2 = readln().toInt()
    print("Digite o 3º nome: ")
    var n3 = readln()
    print("Digite os pontos: ")
    var p3 = readln().toInt()

    if (p1 < p2) {
        val aux = p1; p1 = p2; p2 = aux
        val auxn = n1; n1 = n2; n2 = auxn
    }
    if (p1 < p3) {
        val aux = p1; p1 = p3; p3 = aux
        val auxn = n1; n1 = n3; n3 = auxn
    }
    if (p2 < p3) {
        val aux = p2; p2 = p3; p3 = aux
        val auxn = n2; n2 = n3; n3 = auxn
    }
    println("Vencedor:           $n1 $p1 ptos")
    println("Segundo colocado:   $n2 $p2 ptos")
    println("Terceiro colocado:  $n3 $p3 ptos")
}
