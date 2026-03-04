/*fun main(){
    print("Digite seu nome: ")
    val nome = readln()
    println("Olá, $nome, tudo bem?")
}*/

/*fun main(){
    print("Digite um numero: ")
    val num = readln()!!.trim().toInt()
    if(num.rem(2) == 1){
        println("Numero impar")
    }
    else{
        println("Numero par")
    }
}*/

/*fun main(){
    print("Digite um numero: ")
    val num = readln()!!.toInt()
    print("Digite outro numero: ")
    val num2 = readln()!!.toInt()

    val result = num+num2

    println("O resultado é $result")
}*/

/*fun main(){
    for(i in 1..10){
        println(i)
    }
}*/

/*fun main(){
    val num = readln().toInt()
    for(i in 1..10){
        println(multiply(num, i))
    }
}*/

/*fun main(){
    print("Digite a nota 1: ")
    val nota1 = readln().toDouble()
    print("Digite a nota 2: ")
    val nota2 = readln().toDouble()
    print("Digite a nota 3: ")
    val nota3 = readln().toDouble()
    val media = (nota1 + nota2 + nota3) / 3
    if(media > 7){
        println("Aprovado")
    }
    else{
        println("Reprovado")
    }
}*/

/*fun main(){
    print("Digite uma senha: ")
    val senha = readln()

    val hasEightChar = senha.length >= 8
    val hasNumber = senha.any {it.isDigit()}
    val hasUpperCase = senha.any {it.isUpperCase()}
    if(hasEightChar && hasNumber && hasUpperCase){
        println("Senha validada")
    }
    else{
        println("Senha invalidada")
    }
}*/

/*fun main(){
    print("Digite uma frase: ")
    val frase = readln().lowercase()
    var contador = 0
    for(i in frase){
        if(i == 'a' || i == 'e' || i == 'i' || i == 'o' || i == 'u') contador++
    }
    println("A frase tem $contador vogais")
}*/

/*fun main(){
    println("Escolha uma opção:")
    println("1- Somar")
    println("2- Subtrair")
    println("3- Multiplicar")
    println("4- Dividir")
    print("Opcao: ")
    val opcao = readln().toInt()

    print("Digite um numero: ")
    val numero = readln().toInt()
    print("Digite outro numero: ")
    val outroNumero = readln().toInt()

    when(opcao){
        1 -> println("$numero + $outroNumero = ${numero * outroNumero}")
        2 -> println("$numero - $outroNumero = ${numero - outroNumero}")
        3 -> println("$numero * $outroNumero = ${numero * outroNumero}")
        4 -> println("$numero / $outroNumero = ${numero / outroNumero}")
        else -> println("Opcao invalida")
    }
}*/

/*fun main (){
    print("Digite o valor: ")
    var valor = readLine()!!.toInt()
    var notas100 = valor / 100
    valor %= 100
    var cont50 = valor / 50
    valor %= 50
    var cont20 = valor / 20
    valor %= 20
    var cont10 = valor / 10
    valor %= 10
    var cont5 = valor / 5
    valor %= 5
    var cont2 = valor / 2
    valor %= 2

    println("Notas de 100: $notas100")
    println("Notas de 50: $cont50")
    println("Notas de 20: $cont20")
    println("Notas de 10: $cont10")
    println("Notas de 5: $cont5")
    println("Notas de 2: $cont2")

    if(valor != 0){
        print("O valor restante que nao pode ser sacado é de $valor")
    }
}*/

/*fun main(){
    val numero = (1..100).random()
    var acertou = false
    while(true){
        print("Chute o numero escolhido:")
        val num = readln().toInt()
        if(num > numero){
            println("Menor")
        }
        else if(num < numero){
            println("Maior")
        }
        else{
            acertou = true
            break
        }
    }
    print("Parabens voce acertou!")
}

/*fun isCPFValid(cpf: String?): Boolean {
    if (cpf == null) return false

    val cpfLimpo = cpf.replace(Regex("//D"), "")
    if(cpfLimpo.length != 11 || cpfLimpo.matches(Regex("(\\d)\\1{10}"))){
        return false
    }
    return try{
        val dv1 = calcularDV(cpfLimpo.substring(0, 9), 10)
        val dv2 = calcularDV(cpfLimpo.substring(0, 10), 11)
        val digitado1 = cpfLimpo[9].toString().toInt()
        val digitado2 = cpfLimpo[10].toString().toInt()
        dv1 == digitado1 && dv2 == digitado2
    } catch(e: Exception) {
        false
    }
}

fun calcularDV(cpfBase: String, peso: Int): Int {
    var soma = 0
    var p = peso

    for(digito in cpfBase){
        soma += digito.toString().toInt() * p
        p--
    }
    val resto = soma % 11
    return if(resto < 2) 0 else 11 - resto
}

fun main(){
    println("Esse CPF é valido? ${isCPFValid("42312342321")}")
    println("Esse CPF é valido? ${isCPFValid("12345678910")}")
    println("Esse CPF é valido? ${isCPFValid("38724523443")}")
    println("Esse CPF é valido? ${isCPFValid("44163308806")}")
}*/*/

/*sealed class Pessoa(val nome: String, val sobrenome: String)

class Funcionario(val nomeF: String, val sobrenomeF: String, val salario: Double) : Pessoa(nomeF, sobrenomeF)
class Patrao(val sector: String, val nomeP: String, sobrenomeP: String, val salario: Double) : Pessoa(nomeP, sobrenomeP)


fun greeting(pessoa: Pessoa): String{
    return when (pessoa){
        is Funcionario -> "Olá eu sou ${pessoa.nome} ${pessoa.sobrenome}\n\n"
        is Patrao -> "Olá eu sou ${pessoa.nome} ${pessoa.sobrenome}\n\n"
    }
}

fun criarPatrao(): Patrao{
    print("Setor: ")
    val setor = readln()
    print("Nome: ")
    val nome = readln()
    print("Sobrenome: ")
    val sobrenome = readln()
    print("Salario: ")
    val salario = readln().toDouble()
    return Patrao(
        sector = setor,
        nomeP = nome,
        sobrenomeP = sobrenome,
        salario = salario
    )
}

fun criarFuncionario(): Funcionario{
    val nome = readln()
    print("Sobrenome: ")
    val sobrenome = readln()
    print("Salario: ")
    val salario = readln().toDouble()
    return Funcionario(
        nomeF = nome,
        sobrenomeF = sobrenome,
        salario = salario
    )
}

fun main(){
    while(true){
        println("1 - Criar funcionario")
        println("2 - Criar patrao")
        println("\nNumero da opção: ")
        val op = readln().toInt()
        when (op) {
            1 -> criarFuncionario().let{
                println(greeting(Funcionario(it.nome, it.sobrenome, it.salario)))
            }
            2 -> criarPatrao().let {
                println(greeting(Patrao(it.sector, it.nome, it.sobrenome, it.salario)))
            }
        }

    }
}*/

/*enum class Nivel { BASICO, INTERMEDIARIO, DIFICIL }

data class Usuario(val nome: String, val idade: Int)

data class ConteudoEducacional(var nome: String, val duracao: Int = 60, val nivel: Nivel)

data class Formacao(val nome: String, var conteudos: List<ConteudoEducacional>) {

    val inscritos = mutableListOf<Usuario>()

    fun matricular(usuario: Usuario) {
        inscritos.add(usuario)
        println("Usuario ${usuario.nome} cadastrado com sucesso.")
    }
}

fun main() {
    val user1 = Usuario(nome = "Alexandro", idade = 23)
    val user2 = Usuario(nome = "Jay", idade = 22)
    val matematica = ConteudoEducacional(nome = "Matematica", duracao = 6, nivel = Nivel.INTERMEDIARIO)
    val programacao = ConteudoEducacional(nome = "Programacao", duracao = 18, nivel = Nivel.DIFICIL)
    val ingles = ConteudoEducacional(nome = "Ingles", duracao = 18, nivel = Nivel.BASICO)
    val redes = ConteudoEducacional(nome = "Redes", duracao = 12, nivel = Nivel.INTERMEDIARIO)
    val engSoftware = Formacao(nome = "Engenharia de Software", conteudos = listOf(matematica, programacao, ingles, redes))
    engSoftware.matricular(user1)
    engSoftware.matricular(user2)
}*/

/* class Pais(var habitantes: Double, val taxaCrescimento: Double) {
    val taxa = taxaCrescimento / 100
    fun crescerPopulacaoAnual(): Double {
        val populacao = (habitantes * taxa) + habitantes
        return populacao
    }
}

fun main() {
    val habitantesPaisA = readLine()!!.toDouble();
    val habitantesPaisB = readLine()!!.toDouble();
    val paisA = Pais(habitantesPaisA, taxaCrescimento = 3.0)
    val paisB = Pais(habitantesPaisB, taxaCrescimento = 1.5)

    var quantidadeAnos = 0
    while (paisA.habitantes < paisB.habitantes) {

        paisB.habitantes = paisB.crescerPopulacaoAnual()
        paisA.habitantes = paisA.crescerPopulacaoAnual()

        quantidadeAnos += 1
    }

    println("$quantidadeAnos anos")
}*/

/*class User(val id: Int, val name: String)

/*
 * No Kotlin, a declaração de um objeto (por meio da palavra-chave object)
 * é uma maneira concisa e eficaz de implementar o padrão Singleton.
 */
object UserManager {

    private val users = mutableListOf<User>()

    fun addUser(name: String) {
        users.add(User(id = users.size +1, name = name ))
    }

    fun listUsers() {
        for(i in users.indices) {
            println("${users[i].id} - ${users[i].name}")
        }
    }
}

fun main() {
    val quantity = readLine()!!.toIntOrNull() ?: 0

    for (i in 1..quantity) {
        val name = readLine() ?: ""
        UserManager.addUser(name)
    }

    UserManager.listUsers()
}*/

/*class Product(val name: String, val price: Double, val quantity: Int)

class CustomOrder private constructor(
    val customerName: String,
    val products: List<Product>,
    val total: Double,
    val deliveryAddress: String
) {
    /** Classe interna para "linkar" o Bulder com a classe CustomOrder **/
    class Builder {
        private var customerName: String = ""
        private var products: MutableList<Product> = mutableListOf()
        private var deliveryAddress: String = ""

        fun setCustomerName(name: String) = apply { customerName = name }
        fun addProduct(product: Product) = apply { products.add(product) }
        fun setDeliveryAddress(address: String) = apply { deliveryAddress = address }

        fun build(): CustomOrder {
            var totalPedido = 0.00
            for(i in products.indices){
                totalPedido += products[i].price * products[i].quantity
            }
            return CustomOrder(
                customerName = customerName,
                products = products,
                total = totalPedido,
                deliveryAddress = deliveryAddress
            )

        }
    }

    fun printReceipt() {
        println("${this.customerName}")
        this.products.forEachIndexed { index, product ->
            println("${index + 1}. ${product.name} | ${product.price} | ${product.quantity}")
        }
        println("Total: ${this.total}")
        println("End: ${this.deliveryAddress}")
    }
}

fun main() {
    val customerName = readLine() ?: ""

    val orderBuilder = CustomOrder.Builder().setCustomerName(customerName)

    val numProducts = readLine()?.toIntOrNull() ?: 0
    for (i in 1..numProducts) {
        val productName = readLine() ?: ""
        val productPrice = readLine()?.toDoubleOrNull() ?: 0.0
        val productQuantity = readLine()?.toIntOrNull() ?: 0

        orderBuilder.addProduct(Product(productName, productPrice, productQuantity))
    }

    val deliveryAddress = readLine() ?: ""

    val customOrder = orderBuilder.setDeliveryAddress(deliveryAddress).build()

    customOrder.printReceipt()
}*/


fun main() {
    val titulo = readLine() ?: ""
    val autor = readLine() ?: ""

    val slugTitulo = titulo.generateSlug()
    val slugAutor = autor.generateSlug()

    println("Slug gerado para o livro:")
    println("${slugTitulo}_${slugAutor}")
}

fun String.generateSlug(): String {
    return this
        .lowercase()
        .trim()
        .replace(Regex("[àáâãä]"), "a")
        .replace(Regex("[èéêë]"),"e")
        .replace(Regex("[ìíîï]"),"i")
        .replace(Regex("[ùúûü]"), "u")
        .replace(Regex("[òóôõö]"), "o")
        .replace(Regex("[^a-z0-9]+"), " ")
        .trim()
        .replace(Regex("\\s+"), "-")
}