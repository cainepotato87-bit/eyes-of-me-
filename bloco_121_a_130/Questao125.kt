package questao125

fun main() {
    print("Digite sua idade: ")
    val idade = readln().toInt()
    if (idade >= 65) {
        println("maior de 65")
    } else if (idade >= 18) {
        println("maior de idade")
    } else {
        println("menor de idade")
    }
}
