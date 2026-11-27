package questao068

// Troca de valores usando uma variável auxiliar
fun main() {
    print("Digite o 1º número com ponto: ")
    var a = readln().toDouble()
    print("Digite o 2º número com ponto: ")
    var b = readln().toDouble()
    val aux = a
    a = b
    b = aux
    println("a = $a")
    println("b = $b")
}
