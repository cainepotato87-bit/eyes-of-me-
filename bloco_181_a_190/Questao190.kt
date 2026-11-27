package questao190

// 20 pessoas: imprime o nome se for do sexo masculino e tiver mais de 27 anos
fun main() {
    for (i in 1..20) {
        print("Digite o nome: ")
        val nome = readln()
        print("Digite o sexo (M/F): ")
        val sexo = readln().trim().uppercase()
        print("Digite a idade: ")
        val idade = readln().toInt()
        if (sexo.startsWith("M") && idade > 27) {
            println(nome)
        }
    }
}
