package questao152

// 500 mg por ml e 20 gotas por ml -> cada gota tem 25 mg
fun main() {
    print("Digite o peso (kg): ")
    val peso = readln().toDouble()
    print("Digite a idade: ")
    val idade = readln().toInt()
    val mgPorGota = 500.0 / 20

    if (peso < 5) {
        println("Não pode tomar o remédio porque não tem peso. Consulte o médico.")
    } else {
        val mg = if (idade >= 12) {
            if (peso >= 60) 1000 else 875
        } else if (peso <= 9) {
            125
        } else if (peso <= 16) {
            250
        } else if (peso <= 24) {
            375
        } else if (peso <= 30) {
            500
        } else {
            750
        }
        println("Tomar ${mg / mgPorGota} gotas")
    }
}
