package questao076

// Sucessor circular (0 a 60) sem if e sem laço: (num + 1) % 61
fun main() {
    print("Digite um número entre 0 e 60: ")
    val num = readln().toInt()
    println("sucessor: ${(num + 1) % 61}")
}
