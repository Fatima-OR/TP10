package TP10

class LetterPrinter : Runnable {
    override fun run() {
        for (c in 'A'..'Z') {
            println(c)
            Thread.sleep(500)
        }
    }
}

fun main() {
    val thread = Thread(LetterPrinter())
    thread.start()
}
