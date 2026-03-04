class Carro(var marca: String, var modelo: String, var ano: Int, var nomeDono: String, var velocidade: Int){
    fun acelerar(){
       velocidade += 1
    }
}


fun falaOi(nome: String): String{
    return("Oi ${nome}, tudo bem?")
}

fun main(){
    println("Hello world!")
    println("Im learning kotlin")
    println("Its awesome!")

    val nums = arrayOf(1,2,3,5,7,8,9,13,15)
    if(5 in nums){
        println("Yes")
    }

    println("Existe")

    val dia = (1..2638732).random()
    val diaDaSemana = dia%7
    val resultado = when(diaDaSemana){
        0 -> "Monday"
        1 -> "Tuesday"
        2 -> "Wednesday"
        3 -> "Thursday"
        4 -> "Friday"
        5 -> "Saturday"
        6 -> "Sunday"
        else -> "Invalid day."
    }
    println(resultado)
    println("Digite seu nome: ")
    val nome = readln()
    println(falaOi(nome))
    val c1 = Carro("Ford", "Fiesta", 2013, "Alexa", 0)
    println(c1.marca)
    println(c1.modelo)
    println(c1.ano)
    println(c1.nomeDono)
    c1.acelerar()
    println(c1.velocidade)
}