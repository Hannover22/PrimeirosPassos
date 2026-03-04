fun printMessage(message: String): Unit
{
    println(message)
}

fun describeString(maybeString: String): String {
    if(maybeString == null && maybeString.length == 0){
        return "String of length {$maybeString.length}"
    }
    else{
        return "Empty or null string"
    }
}

fun printMessageWithPrefix(mensagem: String, prefix: String): Unit {
    println("[$prefix] $mensagem")
}

fun sum(a: Int, b: Int): Int {
    return a + b
}

class mutableStack <E> (vararg elements: E) {
    private val elements = elements.toMutableList()
    fun push(element: E) = elements.add(element)
    fun peek(): E = elements.last()
    fun pop() = elements.removeAt(elements.size - 1)
    fun isEmpty() = elements.isEmpty()
    fun size() = elements.size
    fun isNotEmpty() = !isEmpty()
}

fun <E> mutableStackOf(vararg elements: E) = mutableStack(*elements)

fun multiply(a: Int, b: Int) = a * b

fun main(args: Array<String>){
    fun printAll(vararg messages: String){
        for(m in messages) print(m)
    }
    printAll("Mensagem ", "escrita ", "palavra ", "por ", "palavra\n")

    fun printAllWithPrefix(vararg messages: String, prefix: String) {
        for(m in messages) println(prefix + m)
    }
    printAllWithPrefix("Hello", "Hallo", "Salut", prefix = "Greeting")
    fun log(vararg entries: String) {
        printAll(*entries)
    }
    printMessage("Hello World")
    printMessageWithPrefix("Olá", "Mundo")
    printMessageWithPrefix(mensagem = "Isso é ", prefix = "mentira")
    println(sum(1, 2))
    println(multiply(4, 6))

    var neverNull: String = "Isso nao pode ser nulo"

    var nullable: String? = "Isso pode ser nulo"
    nullable = null

    var inferredNonNull = "O compliador assume que nao vai ser nulo"
    inferredNonNull = "null"

    fun strLength(notNull: String?): Int {
        return notNull?.length ?: 0
    }
    strLength(neverNull)
    strLength(nullable)
}