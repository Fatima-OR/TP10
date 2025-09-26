package TP10

fun addition(a: Int, b: Int, callback: (Int) -> Unit) {
    val result = a + b
    callback(result)
}

fun main() {
    addition(5, 3) { result ->
        println("Le résultat est $result")
    }
}
