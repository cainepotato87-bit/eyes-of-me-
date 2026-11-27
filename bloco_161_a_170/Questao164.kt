package questao164

// Simula uma pausa com um laço vazio (não é a melhor técnica; ocupa a CPU)
fun main() {
    println("Comecei")
    for (a in 1..500000000) {
    }
    println("Fim")
}
