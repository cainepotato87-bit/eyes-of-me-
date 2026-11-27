package questao069

// Atenção: com dois Int a divisão seria inteira; converta um deles para Double.
fun main() {
    print("Digite o numerador: ")
    val num = readln().toInt()
    print("Digite o denominador: ")
    val denom = readln().toInt()
    println("decimal: ${num / denom.toDouble()}")
}
