fun main() {

    // Exercício 1
    println("A Bomba foi ativada e explodirá em 30s")
    Thread.sleep(1000)
    for (i in 30 downTo 0) {
        println("$i segundos para a explosão!!!")
        Thread.sleep(1000)
    }
    println("EXPLOSÃO")

    // Exercício 2
    print("Digite o primeiro valor: ")
    val valor1 = readLine()!!.toDouble()

    print("Digite o segundo valor (maior que zero): ")
    var valor2 = readLine()!!.toDouble()
    while (valor2 <= 0) {
        print("Valor inválido! Digite novamente: ")
        valor2 = readLine()!!.toDouble()
    }
    println("Resultado da divisão: ${valor1 / valor2}")

    // Exercício 3
    for (numero in 10 downTo 1) println(numero)

    // Exercício 4
    val soma4 = (15..100).sum()
    val media4 = soma4.toDouble() / (15..100).count()
    println("Média aritmética: $media4")

    // Exercício 5
    print("Digite o primeiro numero: ")
    val n1 = readLine()!!.toInt()
    print("Digite o segundo numero: ")
    val n2 = readLine()!!.toInt()
    println("Média aritmética: ${(n1..n2).average()}")

    // Exercício 6
    var aprovados = 0
    var resposta: String
    do {
        print("Primeira nota: ")
        val nota1 = readLine()!!.toDouble()
        print("Segunda nota: ")
        val nota2 = readLine()!!.toDouble()
        val media = (nota1 + nota2) / 2
        println("Média: $media")
        if (media >= 9.5) { println("Aprovado!"); aprovados++ } else println("Reprovado!")
        print("Calcular outro aluno? S/N: ")
        resposta = readLine()!!.uppercase()
    } while (resposta == "S")
    println("Aprovados: $aprovados")

    // Exercício 7
    val notas = (1..6).map {
        print("Nota $it (0-10): ")
        var nota = readLine()!!.toDouble()
        while (nota < 0 || nota > 10) {
            print("Inválido! Digite novamente: ")
            nota = readLine()!!.toDouble()
        }
        nota
    }
    println("Média final: ${notas.average()}")

    // Exercício 8
    print("Digite um valor maior que zero: ")
    val n = readLine()!!.toInt()
    for (i in 1..n) println(i)

    // Exercício 9
    for (i in 101..110) println(i)

    // Exercício 10
    var dentro = 0; var fora = 0
    repeat(10) { i ->
        print("Digite o valor ${i + 1}: ")
        val valor = readLine()!!.toInt()
        if (valor in 24..42) dentro++ else fora++
    }
    println("Dentro (24-42): $dentro | Fora: $fora")

    // Exercício 11
    print("Digite o valor de N: ")
    val nTab = readLine()!!.toInt()
    for (a in 1..nTab) {
        println("Tabuada do $a:")
        for (b in 1..10) println("$a x $b = ${a * b}")
        println()
    }
}