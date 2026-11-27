package questao140

// Desconto de 30% para nomes que começam com A, D, M ou S
fun main() {
    print("Digite o nome: ")
    val nome = readln().trim()
    print("Digite o valor da conta: ")
    val vc = readln().toDouble()
    val inicial = nome.firstOrNull()?.uppercaseChar()
    if (inicial == 'A' || inicial == 'D' || inicial == 'M' || inicial == 'S') {
        println("$nome valor da conta com desconto: R$ ${"%.2f".format(vc * 0.7)}")
    } else {
        println("Que pena. Nesta semana o desconto não é para seu nome; mas continue nos prestigiando que sua vez chegará")
    }
}
