package questao132

// Converte reais para franco suíço (f), libra (l), dólar (d) ou marco alemão (m)
fun main() {
    print("Digite o valor em reais a ser convertido: ")
    val r = readln().toDouble()
    print("Digite f - franco suíço, l - libra esterlina, d - dólar, m - marco alemão: ")
    val moeda = readln().trim().lowercase()

    if (moeda == "f") {
        print("Digite o valor de um franco suíço em reais: ")
        val f = readln().toDouble()
        println("Total de francos suíços: ${r / f}")
    } else if (moeda == "l") {
        print("Digite o valor de uma libra esterlina em reais: ")
        val l = readln().toDouble()
        println("Total de libras esterlinas: ${r / l}")
    } else if (moeda == "d") {
        print("Digite o valor de um dólar em reais: ")
        val d = readln().toDouble()
        println("Total de dólares: ${r / d}")
    } else if (moeda == "m") {
        print("Digite o valor de um marco alemão em reais: ")
        val m = readln().toDouble()
        println("Total de marcos alemães: ${r / m}")
    } else {
        println("moeda desconhecida")
    }
}
