package questao067

// prestação = valor + (valor * (taxa / 100) * tempo)
fun main() {
    print("Digite o valor da prestação: ")
    val valor = readln().toDouble()
    print("Digite a taxa: ")
    val taxa = readln().toDouble()
    print("Digite o tempo (número de meses): ")
    val tempo = readln().toInt()
    val prest = valor + (valor * (taxa / 100) * tempo)
    println("O valor da prestação em atraso é = $prest")
}
