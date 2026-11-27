package questao208

// 10 primeiros termos da série de Fibonacci (1, 1, 2, 3, 5, ...)
fun main() {
    var anterior = 0
    var atual = 1
    for (i in 1..10) {
        println(atual)
        val proximo = anterior + atual
        anterior = atual
        atual = proximo
    }
}
