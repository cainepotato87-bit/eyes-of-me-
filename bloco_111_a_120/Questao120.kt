package questao120

// Guarda os três números em maior, intermediário e menor (números diferentes)
fun main() {
    print("Digite o 1º número: ")
    val a = readln().toDouble()
    print("Digite o 2º número: ")
    val b = readln().toDouble()
    print("Digite o 3º número: ")
    val c = readln().toDouble()

    val maior: Double
    val intermediario: Double
    val menor: Double
    if (a > b) {
        if (c > a) {
            maior = c; intermediario = a; menor = b
        } else if (c > b) {
            maior = a; intermediario = c; menor = b
        } else {
            maior = a; intermediario = b; menor = c
        }
    } else {
        if (c > b) {
            maior = c; intermediario = b; menor = a
        } else if (c > a) {
            maior = b; intermediario = c; menor = a
        } else {
            maior = b; intermediario = a; menor = c
        }
    }
    println("maior: $maior")
    println("intermediário: $intermediario")
    println("menor: $menor")
}
