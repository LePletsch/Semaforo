import java.lang.Thread.sleep

fun main() {

    val carros : ArrayDeque<String> = ArrayDeque<String>()

    for (i in 1..2) {

        val fechado = Thread {
            val semaforo  = "Semáforo  fechado"
            println(semaforo)
            for (i in 1..5) {
                sleep(2000)
                carros.add("Carro $i")
                print(carros.last())
                println(" esperando")
            }
            println()
        }
        fechado.start()
        fechado.join()

        val aberto = Thread {
            val semaforo = "Semáforo aberto"
            println(semaforo)
            for (i in 1..5) {
                sleep(1000)
                print(carros.first())
                println(" passou")
                carros.removeFirst()
            }
            println()
        }
        aberto.start()
        aberto.join()
    }

}