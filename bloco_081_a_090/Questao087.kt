package questao087

// Capital do Brasil: cobre as grafias aceitas
fun main() {
    print("Qual a capital do Brasil? ")
    val resp = readln().trim()

    if (resp == "BRASÍLIA" || resp == "Brasília") {
        println("PARABÉNS!")
    } else if (resp in listOf("brasília", "Brazília", "brazília", "BRAZÍLIA")) {
        println("CERTO! Mas atenção para a grafia: Brasília ou BRASÍLIA")
    } else {
        println("ERRADO! ESTUDE MAIS!")
    }
}
