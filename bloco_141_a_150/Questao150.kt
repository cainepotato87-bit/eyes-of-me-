package questao150

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// Quadrantes pares (2º e 4º): seno. Quadrantes ímpares (1º e 3º): co-seno.
fun main() {
    print("Digite o ângulo em graus (0 a 360): ")
    val ang = readln().toDouble()
    val rang = ang * PI / 180
    if ((ang > 90 && ang <= 180) || (ang > 270 && ang <= 360)) {
        println("seno: ${sin(rang)}")
    } else {
        println("co-seno: ${cos(rang)}")
    }
}
