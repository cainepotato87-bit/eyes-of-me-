package questao081

// Dígito verificador de conta de 3 dígitos:
// soma a conta com o inverso, multiplica cada dígito pela posição e pega o último dígito.
fun main() {
    print("Digite a conta de três dígitos: ")
    val conta = readln().toInt()
    var d1 = conta / 100
    var d2 = conta % 100 / 10
    var d3 = conta % 10
    val inverso = d3 * 100 + d2 * 10 + d1
    val soma = conta + inverso
    d1 = (soma / 100) * 1
    d2 = (soma % 100 / 10) * 2
    d3 = (soma % 10) * 3
    val digito = (d1 + d2 + d3) % 10
    println("dígito verificador: $digito")
}
