package questao007

// Algoritmo 7: fazer uma prova
// Simplificação: cada tentativa gasta 1 minuto.
fun main() {
    print("Quantas questões estão em branco? ")
    var emBranco = readln().toInt()
    print("Quantos minutos faltam? ")
    var tempo = readln().toInt()

    println("1 - ler a prova")
    println("2 - pegar a caneta")
    while (emBranco > 0 && tempo > 0) {
        print("Sabe a questão? (s/n): ")
        val sabe = readln().trim().lowercase() == "s"
        if (sabe) {
            println("   resolvê-la")
            emBranco--
        } else {
            println("   pular para outra")
        }
        tempo--
    }
    println("4 - entregar a prova (em branco: $emBranco, tempo restante: $tempo min)")
}
