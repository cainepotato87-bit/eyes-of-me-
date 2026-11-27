package questao191

// Números de 0 até o limite, de incr em incr
fun main() {
    print("Digite o limite superior: ")
    val limite = readln().toInt()
    print("Digite o incremento: ")
    val incr = readln().toInt()
    for (i in 0..limite step incr) {
        print("$i ")
    }
    println()
}
