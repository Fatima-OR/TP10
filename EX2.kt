package TP10

fun main() {
    val countingThread = Thread {
        try {
            for (i in 1..10) {
                println(i)
                Thread.sleep(1000)
            }
        } catch (e: InterruptedException) {
            println("Le comptage a été arrêté !")
        }
    }

    countingThread.start()
    Thread.sleep(5000)
    countingThread.interrupt()
}
