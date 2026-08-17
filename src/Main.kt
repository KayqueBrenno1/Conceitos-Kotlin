/*
* Objetivo: Aprender os conceitos básicos de Kotlin
* Autor: Kayque Brenno Ferreira Almeida
* Data: 17/08/2026
*/

fun main() {
    println("Hello World!")
    val pi = 3.14
    var idade = 27
    println(idade)
    idade = 28
    println(idade)

    println("\n=========== Segundo exemplo ===========")

    var idadeTipada: Int = 17
    idadeTipada = 18

    var altura = 1.71
    altura = 1.80

    println(idadeTipada)
    println(altura)

    println("\n=========== Terceiro exemplo ===========")

    val texto = "Bom dia, pessoal!"
    println(texto)
    println(texto.length)
    println(texto.uppercase())
    println(texto.contains("pessoal"))

    println("\n=========== Quarto exemplo ===========")

    val nome = "Kayque"
    val idadeInterpolada = 17

    println("Bom dia $nome! Logo logo você fará ${idadeInterpolada + 1} anos!")

    println("\n=========== Quinto exemplo ===========")

    val textoQuebrado = """
        Texto escrito
        em várias linhas
        para teste
    """.trimIndent()

    println(textoQuebrado)

    println("\n=========== Sexto exemplo ===========")

    val caracter = '%'
    println(caracter) // Char: Armazena um único caractere. Usamos apenas aspas simples ''

    println("\n=========== Sétimo exemplo ===========")

    val bloqueado: Boolean = false
    println(bloqueado)

    println("\n=========== Tipos Numérico ===========")
    val int: Int = 2147483647 // Intervalo de -2147483648 até 2147483647
    println("INT: $int")

    val long: Long = 7000000000L // Armazena um valor de 64 bits, é obrigatório adicionar um "L" quando o valor ultrapassa o limite do INT
    println("LONG: $long")

    val longFormatado = 7_000_000_000L // Uso de "_" para separar centenas e melhorar a leitura

    val float: Float = 73.505050F // Armazena um valor decimal de até 32 bits, é obrigatório adicionar um "F" ao final
    println("FLOAT: $float")

    val double: Double = 1.01010101010101 // Armazena um valor decimal de até 64 bits
    println("DOUBLE: $double")

    // O Kotlin não faz conversão automática entre tipos númericos
    val x: Int = 10
    val y: Double = x.toDouble() // Obrigatório
    // val z: Double = x // Não funciona
    println("Exemplo de conversão (toDouble): $x, $y")
}