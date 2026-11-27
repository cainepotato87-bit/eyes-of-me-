package questao101

fun main() {
    print("Digite o número: ")
    val num = readln().toDouble()
    if (num > 20 && num < 90) {
        println("o número está na faixa de 20 a 90, exclusive")
    } else {
        println("o número está fora da faixa de 20 a 90")
    }
}
