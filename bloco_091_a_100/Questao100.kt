package questao100

// Número formado pelas casas das unidades de milhar e das centenas = num / 100
fun main() {
    print("Número de 4 algarismos: ")
    val num = readln().toInt()
    val c = num / 100
    if (c % 4 == 0) {
        println("o número $c é múltiplo de 4")
    } else {
        println("o número $c não é múltiplo de 4")
    }
}
