import pt.isel.canvas.*


fun main() {
  /*  val numeros = listOf(1,2,3)
    var total = 0

    for (numero in numeros) {
        total += numero
    }

    println(total)

    numeros.sum()
    println(numeros.meuSum())

    val notas = listOf("Bom", "Excelente")
    val resultado = notas.meuMapIndexed { indice, nota ->
        "Aluno $indice -> $nota"
    }
    println(resultado) //[Aluno 0 -> Bom, Aluno 1 -> Excelente]

    val resultado2 = notas.meuFilterIndexed { indice, nota ->
        indice % 2 == 0
    }
    println(resultado2) //[Bom]
    */

    val phrase = listOf("uma", "frase", "www")
    //val word = phrase.first { it.length == 1 } //o elemento que satisfaz esta condição não existe. A função rebenta com excepção.
    //println(word)
    val wordNullable = phrase.firstOrNull() { it.length == 1 } //retorna null
    if (wordNullable != null)
        println(wordNullable)
    else
        println("Não existe o elemento pesquisado")

    println(wordNullable?:"não existe")

1.times(2) // 1 * 2
//    onStart {
//
//    }
//    onFinish {
//
//    }
}


fun List<String>.meuFilterIndexed(
    criterio: (Int, String) -> Boolean): List<String> {
    var resultado = listOf<String>()

    for (i in indices) {
        if (criterio(i, this[i])) {
            resultado = resultado + this[i]
        }
    }
    return resultado
}

fun List<String>.meuMapIndexed(
    transformacao: (Int, String) -> String
): List<String> {

    var resultado = listOf<String>()

    for (i in indices) {
        resultado = resultado + transformacao(i, this[i])
    }

    return resultado
}

fun List<Int>.meuSum(): Int {

    var total = 0

    for (numero in this) {
        total += numero
    }

    return total
}
