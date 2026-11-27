package questao004

// Algoritmo 4: fim de semana (if/else)
fun main() {
    print("Vai fazer sol? (s/n): ")
    val sol = readln().trim().lowercase() == "s"

    println("1 - ver a previsão do tempo")
    if (sol) {
        println("2 - ir à praia")
    } else {
        println("2 - ir estudar")
    }
    println("3 - almoçar")
    println("4 - ver televisão")
    println("5 - dormir")
}
