package questao210

// Série de Fetucci: termo ímpar = soma dos dois anteriores; termo par = diferença
fun main() {
    print("Entre com o 1º termo: ")
    var a1 = readln().toInt()
    print("Entre com o 2º termo: ")
    var a2 = readln().toInt()
    print("$a1 $a2 ")
    for (i in 3..10) {
        val termo = if (i % 2 == 0) a2 - a1 else a2 + a1
        print("$termo ")
        a1 = a2
        a2 = termo
    }
    println()
}
