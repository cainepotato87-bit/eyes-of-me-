package questao048

// 100 kW custam 1/7 do salário mínimo, então 1 kW custa salário / 700
fun main() {
    print("Entre com o salário mínimo: ")
    val sm = readln().toDouble()
    print("Entre com a quantidade em quilowatts: ")
    val qtdade = readln().toDouble()
    val preco = sm / 700
    val valorPagar = preco * qtdade
    val valorDesconto = valorPagar * 0.9
    println("preço do quilowatt: $preco")
    println("valor a ser pago: $valorPagar")
    println("valor com desconto de 10%: $valorDesconto")
}
