package questao075

// Engordar 12% = multiplicar por 1.12
fun main() {
    print("Entre com seu peso, só a parte inteira (kg): ")
    val peso = readln().toInt()
    val pesoGramas = peso * 1000
    val novoPeso = (pesoGramas * 1.12).toInt()
    println("peso em gramas: $pesoGramas")
    println("novo peso: $novoPeso")
}
