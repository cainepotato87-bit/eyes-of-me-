package questao040

// Em Kotlin, Int / Int já é divisão inteira (o "div" do livro)
fun main() {
    print("Entre com o dividendo: ")
    val dividendo = readln().toInt()
    print("Entre com o divisor: ")
    val divisor = readln().toInt()
    val quociente = dividendo / divisor
    val resto = dividendo % divisor
    println()
    println("dividendo: $dividendo")
    println("divisor: $divisor")
    println("quociente: $quociente")
    println("resto: $resto")
}
