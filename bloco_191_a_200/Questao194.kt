package questao194

// Imprime de 1 até num e o produto desses números
fun main() {
    print("Digite um número: ")
    val num = readln().toInt()
    var produto = 1L
    for (i in 1..num) {
        produto *= i
        print("$i ")
    }
    println("\nProduto de 1 a $num: $produto")
}
