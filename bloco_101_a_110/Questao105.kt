package questao105

fun main() {
    print("Digite a sigla do estado: ")
    val sigla = readln().trim().uppercase()
    if (sigla == "RJ") {
        println("carioca")
    } else if (sigla == "SP") {
        println("paulista")
    } else if (sigla == "MG") {
        println("mineiro")
    } else {
        println("outros estados")
    }
}
