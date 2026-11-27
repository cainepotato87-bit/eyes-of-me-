package questao151

// IMC = peso / altura²
fun main() {
    print("Digite o nome do paciente: ")
    val nome = readln()
    print("Digite o peso (kg): ")
    val peso = readln().toDouble()
    print("Digite a altura (m): ")
    val altura = readln().toDouble()
    val imc = peso / (altura * altura)
    val faixa = if (imc < 20) {
        "abaixo do peso"
    } else if (imc <= 25) {
        "normal"
    } else if (imc <= 30) {
        "excesso de peso"
    } else if (imc <= 35) {
        "obesidade"
    } else {
        "obesidade mórbida"
    }
    println("$nome: $faixa (IMC = ${"%.2f".format(imc)})")
}
