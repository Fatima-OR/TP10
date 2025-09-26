package TP10

class Person {
    lateinit var name: String
    val description: String by lazy { "Nom: $name" }
}

fun main() {
    val person = Person()

    try {
        println(person.description)
    } catch (e: UninitializedPropertyAccessException) {
        println("La propriété name n'est pas encore initialisée !")
    }

    person.name = "Alice"
    println(person.description)
}
