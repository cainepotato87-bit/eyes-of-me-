package questao055

fun main() {
    print("Medida da diagonal maior: ")
    val diagMaior = readln().toDouble()
    print("Medida da diagonal menor: ")
    val diagMenor = readln().toDouble()
    val area = diagMaior * diagMenor / 2
    println("área = $area")
}
