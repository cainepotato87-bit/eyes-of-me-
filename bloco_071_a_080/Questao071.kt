package questao071

fun main() {
    print("Entre com a hora atual: ")
    val hora = readln().toInt()
    print("Entre com os minutos: ")
    val minuto = readln().toInt()
    val totalMinutos = hora * 60 + minuto
    println("Até agora se passaram: $totalMinutos minutos")
}
