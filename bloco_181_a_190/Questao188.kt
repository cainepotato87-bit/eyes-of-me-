package questao188

// Tabela de polegadas para centímetros (1 pol = 2,54 cm)
fun main() {
    println("Conversão de polegadas para centímetros")
    for (l in 1..20) {
        println("$l polegada(s) equivale(m) a ${"%.2f".format(l * 2.54)} cm")
    }
}
