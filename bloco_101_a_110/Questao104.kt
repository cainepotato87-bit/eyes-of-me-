package questao104

fun main() {
    print("Digite o nome: ")
    val nome = readln()
    print("Digite o sexo (F/M): ")
    val sexo = readln().trim()
    print("Digite a idade: ")
    val idade = readln().toInt()
    if ((sexo == "F" || sexo == "f") && idade < 25) {
        println("$nome ACEITA")
    } else {
        println("$nome NÃO ACEITA")
    }
}
