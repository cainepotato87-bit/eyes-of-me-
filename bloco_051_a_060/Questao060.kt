package questao060

// 10º termo de uma PA: a10 = a1 + 9 * razão
fun main() {
    print("Entrar com o 1º termo: ")
    val termo = readln().toInt()
    print("Entrar com a razão: ")
    val razao = readln().toInt()
    val decimo = termo + 9 * razao
    println("O 10º termo desta P.A. é: $decimo")
}
