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

    /***************************
        * Data: 20/08/2026
    ****************************/

    println("\n===== Conversão de Tipo mais Forte =====")
    val xxx: Int = 10
    val yyy: Double = 2.5
    val resultadoZ = xxx * yyy
    println(resultadoZ)

    println("\n===== Operadores Aritméticos =====")
    val a = 10
    val b = 3

    println(a + b) // 13
    println(a - b) // 7
    println(a * b) // 30
    println(a / b) // 3
    println(a % b) // 1 (resto da divisão)

    println("\n===== Operadores de Comparação =====")
    val aa = 5
    val bb = 10

    println(aa == bb) // false
    println(aa != bb) // true
    println(aa > bb) // false
    println(aa < bb) // true
    println(aa >= bb) // false
    println(aa <= bb) // true

    println("\nOperadores de Atribuição")
    var xxxx = 10
    xxxx += 5
    xxxx -= 5
    xxxx *= 5
    xxxx /= 5
    xxxx %= 5
    println(xxxx)

    println("\nOperadores Lógicos")
    val idade2 = 20
    val habilitacao = true

    println(idade2 >= 18 && habilitacao)
    println(idade2 >= 18 || habilitacao)
    println(!habilitacao)

    println("\nFunções")
    //Estrutura Básica
    fun nomeDaFuncao() {
        println("Função de teste")
    }
    nomeDaFuncao()

    println("\nFunção com Parâmetro")
    fun mandaSalve(nome: String) {
        println("Salve $nome!")
    }
    mandaSalve("Kayque")

    println("\nFunção com Parâmetro de valor padrão")
    fun mandaSalve2(nome: String = "Kayque") {
        println("Salve $nome!")
    }
    mandaSalve2()

    fun mensagemParabens(nome: String, idade: Int) {
        println("Parabéns $nome, pelos $idade anos de vida!")
    }
    mensagemParabens("Kayque", 18)

    println("\nFunções com retorno")
    fun soma(a: Int, b: Int): Int { // Se a função tem um retorno, é obrigatório declarar o tipo do retorno
        return a + b
    }
    val result = soma(10, 3)
    println(result)

    fun somaDiferente(a: Int, b: Int) = a + b
    val resultDiferente = somaDiferente(10, 3)
    println(resultDiferente)

    println("\nFunção em Seta com retorno")
    val somaSeta: (Int, Int) -> Int = { a, b -> a + b }
    val resultSomaSeta = somaSeta(8, 4)
    println(resultSomaSeta)

    println("\nEstrutura de Decisão if/else")
    val numero = 18
    if (numero >= 18)
        println("Maior de idade")
    else
        println("Menor de idade")

    println("\nEstrutura de Decisão if/else encadeado")
    val valor = 7
    if (valor >= 9)
        println("EXCELENTE")
    else if (valor >= 6)
        println("BOM")
    else
        println("REPROVADO")

    println("\nIF pode ser usado como expressão que retorna valor")
    val idadeIF = 20
    val status = if (idadeIF >= 18)
        "Maior de idade"
    else
        "Menor de idade"

    println(status)

    println("\nTernário")
    val idadeTer = 20
    println(if (idadeTer >= 18) "Maior de idade" else "Menor de idade")

    println("\nEstrutra de decisão - when")
    // Exemplo 1
    val dia = 3
    when (dia) {
        1 -> println("Domingo")
        2 -> println("Segunda")
        3 -> println("Terça")
        else -> println("Dia inválido")
    }

    // Exemplo 2
    val nota = 9
    when (nota) {
        9, 10 -> println("Excelente")
        7, 8 -> println("Bom")
        6 -> println("Regular")
        else -> println("Reprovado")
    }

    //Exemplo 3
    val dia2 = 4
    val nomeDia = when (dia2) {
        1 -> "Domingo"
        2 -> "Segunda"
        3 -> "Terça"
        4 -> "Quarta"
        else -> "Outro dia"
    }
    println(nomeDia)

    // Exemplo 4
    val nota2 = 4
    when {
        nota2 >= 9 -> println("Excelente")
        nota2 >= 6 -> println("Regular")
        else -> println("Reprovado")
    }

    /*********************************************************************************
     * NULL SAFETY - Em Java há um problema quando uma variável possui um valor nulo,
     * e tentamos utilizá-la, um erro conhecido por null pointer exception
     *********************************************************************************/

    println("\nNull Safety")
    //Exemplo 1
    var nomeNull: String? = "Kayque"
    nomeNull = null

    if (nomeNull != null)
        println(nomeNull.length)

    //Exemplo 2
    var nomeNull2: String? = null
    println(nomeNull2?.length)

    println("\nArray")
    // Exemplo 1
    var numeros = arrayOf(1, 2, 2)
    println(numeros[0]) // 1

    numeros[1] = 50
    println(numeros[1]) // 50

    // Exemplo 2
    var numeros2 = arrayOf(1, 2, 2)

    //numeros2[2] = "Kayque" // Não funciona (type mismatch)
    //println(numeros2[3]) // Não funciona (index out of bounds)

    println("\nList")
    var frutas = listOf("Banana", "Maçã", "Laranja")

    println(frutas[0])
    // frutas.add("Limão") // Não existe
    // frutas.remove(2) // Não existe
    println(frutas.size)
    println(frutas.first())
    println(frutas.last())
    println(frutas.contains("Maçã"))

    /***************************
        * Data: 24/08/2026
     ****************************/

    println("\nMutableList")
    var carros = mutableListOf("Corsa", "Celta")

    println(carros.size) // 2
    println(carros.last()) // Celta
    println(carros.add("Fusca"))
    println(carros.last()) // Fusca

    println("\nSet")
    // Set - Imutável
    val cores = setOf("Azul", "Verde", "Azul")

    println(cores)
    //cores.add("Azul") // Não funciona
    //cores.remove("Verde") // Não funciona

    println("\nMutableSet")
    val cores2 = mutableSetOf("Azul", "Verde", "Azul")

    cores2.add("Amarelo")
    cores2.add("Azul") // Ignorado
    cores2.remove("Verde")
    println(cores2)

    println("\nMap")
    val pessoas = mapOf(
        "João" to 25,
        "Maria" to 26
    )

    println(pessoas["João"]) // 25
    println(pessoas["Pedro"]) // Null
    //pessoas["Maria"] = 27 // Não funciona

    println("\nMutableMap")
    val produtos = mutableMapOf(
        "PC" to "Computador",
        "CL" to "Celular"
    )

    println(produtos["PC"]) // Computador
    produtos["MS"] = "Mouse"
    produtos.remove("PC")
    println(produtos)

    println("\nWhile")
    var i = 0 // Serve como contador

    while (i < 10) {
        println(i)
        i++ // Encrementa no contador
    }

    println("\nOperadores de Intervalo")
    1 .. 5 // 1 a 5
    1 until 5 // 1 a 4
    5 downTo 1 // 5 a 1
    1 .. 10 step 2 // 1, 3, 5, 7, 9

    println("\nFOR")
    for (i in 1 .. 5) {
        println(i)
    }

    // Exemplo 2
    val carrosFor = listOf("Corsa", "Celta", "Fusca")

    for (carro in carrosFor) {
        println(carro)
    }

    // Exemplo 3
    val carrosIndice = listOf("Corsa", "Celta", "Fusca")

    for (indice in carrosIndice.indices) {
        println(indice)
    }

    val carrosWithIndex = listOf("Corsa", "Celta", "Fusca")

    for ((indice, carro) in carrosWithIndex.withIndex()) {
        println("O $carro está na posição $indice")
    }

    println("\nWhen com IN")
    val idadeIN = 15

    when (idadeIN) {
        in 0 .. 12 -> println("Criança")
        in 13 .. 17 -> println("Adolescente")
        in 18 .. 59 -> println("Adulto")
        else -> println("Idoso")
    }

    /***************************
     * Data: 27/08/2026
     ****************************/

    println("\nFilter")
    val numFilter = (1 .. 10).toList()

    val pares = numFilter.filter { numero -> numero % 2 == 0 }
    println(pares)

    println("\nFilter curto")
    val numFilterCurto = (1 .. 10).toList()

    val paresCurto = numFilterCurto.filter { it % 2 == 0 }
    println(paresCurto)

    println("\nMAP")
    val numMap = (1 .. 10).toList()

    val dobroMap = numMap.map { numero -> numero * 2 }
    println(dobroMap)

    println("\nMAP curto")
    val numMapCurto = (1 .. 10).toList()

    val dobroMapCurto = numMapCurto.map { it * 2 }
    println(dobroMapCurto)

    println("\nReduce")
    val numReduce = (1 .. 10).toList()

    val somaReduce = numReduce.reduce { acumulador, numero -> acumulador + numero }
    println(somaReduce)

    println("\nReduce Encadeado")
    val numReduceEncadeado = (1 .. 10).toList()

    val resultReduceEncadeado = numReduceEncadeado
        .filter { it % 2 == 0 }
        .map { it * 2 }
        .reduce { acc, n -> acc + n }

    println(resultReduceEncadeado)
}