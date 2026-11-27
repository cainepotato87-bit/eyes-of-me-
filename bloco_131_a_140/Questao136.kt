package questao136

// Valor do plano de saúde por faixa etária
fun main() {
    print("Entre com o nome: ")
    val nome = readln()
    print("Entre com a idade: ")
    val idade = readln().toInt()
    val valor = if (idade <= 10) {
        30
    } else if (idade <= 29) {
        60
    } else if (idade <= 45) {
        120
    } else if (idade <= 59) {
        150
    } else if (idade <= 65) {
        250
    } else {
        400
    }
    println("$nome pagará R$ $valor,00")
}
