package questao099

fun main() {
    print("Número de 3 algarismos: ")
    val num = readln().toInt()
    val c = num / 100
    if (c % 2 == 0) {
        println("o algarismo das centenas é par: $c")
    } else {
        println("o algarismo das centenas é ímpar: $c")
    }
}
