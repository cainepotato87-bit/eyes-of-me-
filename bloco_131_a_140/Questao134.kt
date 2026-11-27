package questao134

// Categoria de natação por idade
fun main() {
    print("Entre com a idade: ")
    val idade = readln().toInt()
    if (idade < 5) {
        println("não existe categoria para essa idade")
    } else if (idade <= 7) {
        println("categoria Infantil A")
    } else if (idade <= 10) {
        println("categoria Infantil B")
    } else if (idade <= 13) {
        println("categoria Juvenil A")
    } else if (idade <= 17) {
        println("categoria Juvenil B")
    } else {
        println("categoria Sênior")
    }
}
