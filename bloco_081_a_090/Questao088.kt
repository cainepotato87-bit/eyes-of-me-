package questao088

// Calculadora com if/else aninhados
fun main() {
    println("\t\t\t\t*************")
    println("\t\t\t\t*CALCULADORA*")
    println("\t\t\t\t*************")
    println("\n\t\t\t\t+ para somar")
    println("\t\t\t\t- para subtrair")
    println("\t\t\t\t* para multiplicar")
    println("\t\t\t\t/ para dividir")
    print("\n\t\t\t\tDigite a opção: ")
    val resp = readln().trim()

    if (resp == "+" || resp == "-" || resp == "*" || resp == "/") {
        print("Digite o 1º número com ponto: ")
        val a = readln().toDouble()
        print("Digite o 2º número com ponto: ")
        val b = readln().toDouble()
        if (resp == "+") {
            println("SOMA: ${a + b}")
        } else if (resp == "-") {
            println("SUBTRAÇÃO: ${a - b}")
        } else if (resp == "*") {
            println("MULTIPLICAÇÃO: ${a * b}")
        } else {
            println("DIVISÃO: ${a / b}")
        }
    } else {
        println("OPÇÃO NÃO DISPONÍVEL!")
    }
}
