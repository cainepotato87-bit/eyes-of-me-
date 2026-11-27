package questao209

// Série de Ricci: os dois primeiros termos são fornecidos pelo usuário
fun main() {
    print("Entre com o 1º termo: ")
    var a1 = readln().toInt()
    print("Entre com o 2º termo: ")
    var a2 = readln().toInt()
    print("Entre com n termos: ")
    val n = readln().toInt()

    var soma = a1 + a2
    if (n >= 3) {
        print("$a1 $a2 ")
        for (i in 1..n - 2) {
            val termo = a1 + a2
            a1 = a2
            a2 = termo
            print("$termo ")
            soma += termo
        }
        println("\nSoma: $soma")
    } else {
        println("Não tem série")
    }
}
