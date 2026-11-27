package questao112

fun main() {
    print("Digite o 1º número: ")
    val a = readln().toDouble()
    print("Digite o 2º número: ")
    val b = readln().toDouble()
    if (a < b) {
        println("menor: $a")
    } else {
        println("menor: $b")
    }
}
