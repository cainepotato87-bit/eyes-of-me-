package questao066

// distância = tempo * velocidade; litros = distância / 12
fun main() {
    print("Digite o tempo gasto (horas): ")
    val tempo = readln().toDouble()
    print("Digite a velocidade média (km/h): ")
    val vel = readln().toDouble()
    val dist = tempo * vel
    val litros = dist / 12
    println("velocidade = $vel")
    println("tempo = $tempo")
    println("distância = $dist")
    println("litros = $litros")
}
