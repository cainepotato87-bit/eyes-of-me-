package questao163

// for dentro de for: 3 voltas na lagoa, 5 abdominais por volta
fun main() {
    for (volta in 1..3) {
        println("${volta}ª volta na Lagoa")
        for (abdominal in 1..5) {
            println("  ${abdominal}º abdominal")
        }
    }
}
