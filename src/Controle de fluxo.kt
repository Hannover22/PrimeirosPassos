fun cases(obj: Any?){
    when(obj){
        1 -> println("One")
        2 -> println("Two")
        3 -> println("Three")
        "Hello" -> println("Greeting")
        is Long -> println("Long")
        !is String -> println("Not a string")
        else -> println("Unknown")
    }
}

fun whenAssign(obj: Any?): Any{
    val result = when (obj) {
        1 -> "One"
        2 -> "Two"
        "Hello" -> "Greeting"
        is Long -> "Long"
        is String -> 42
        else -> "Unknown"
    }
    return result
}

fun main(){
    cases(1)
    cases("Hello")
    cases(null)
    cases(7213648273648276486)
    println(whenAssign(42))
    println(whenAssign(217368273124235434))
    println(whenAssign(null))
    println(whenAssign("Hi"))   
}