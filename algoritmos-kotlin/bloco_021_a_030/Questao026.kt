package questao026

// Data ddmmaa -> mmddaa
// Obs.: se a data começar com 0 (ex.: 050326), digite sem o zero (50326).
fun main() {
    print("Digite a data no formato DDMMAA: ")
    val data = readln().toInt()
    val dia = data / 10000
    val mes = data % 10000 / 100
    val ano = data % 100
    val novaData = mes * 10000 + dia * 100 + ano
    println("DIA: $dia")
    println("MES: $mes")
    println("ANO: $ano")
    println("Nova data (mmddaa): ${"%06d".format(novaData)}")
}
