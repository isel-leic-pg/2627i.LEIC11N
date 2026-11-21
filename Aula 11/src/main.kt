
enum class DiaSemana {
    SEGUNDA,
    TERCA,
    QUARTA,
    QUINTA,
    SEXTA,
    SABADO,
    DOMINGO
}

fun main() {
    val hoje: DiaSemana //criar uma variável

    hoje = DiaSemana.SABADO //atribuir um valor
    println(DiaSemana.SEGUNDA) // "SEGUNDA"

    println(hoje) //output: SABADO

    when (hoje) {
        DiaSemana.SEGUNDA -> println("Início da semana")
        DiaSemana.TERCA -> println("Aulas")
        DiaSemana.QUARTA -> println("Aulas")
        DiaSemana.QUINTA -> println("Aulas")
        DiaSemana.SEXTA -> println("Último dia útil")
        DiaSemana.SABADO -> println("Aulas e Fim de semana")
        DiaSemana.DOMINGO -> println("Fim de semana")
    }
    // O enumerado SEGUNDA tem o número de ordem 0
    println("O enumerado ${DiaSemana.SEGUNDA.name} tem o número de ordem ${DiaSemana.SEGUNDA.ordinal}")

    //O enumerado SABADO tem o número de ordem 5
    println("O enumerado ${hoje.name} tem o número de ordem ${hoje.ordinal}")

    println("comparação: ${DiaSemana.SEGUNDA > DiaSemana.DOMINGO}")

    DiaSemana.entries.forEach { println("ordinal ${it.ordinal})") }
    DiaSemana.entries.size //7
    DiaSemana.entries[1] // TERCA
    DiaSemana.entries.filter { it == DiaSemana.DOMINGO}
    DiaSemana.entries.random()

    val segunda: DiaSemana
    segunda = DiaSemana.valueOf("SEGUNDA")

    println(Dir.UP.arrow)
    Dir.UP.show()
    println(Dir.UP.isGoingToRight())
    println(Dir.UP.reverse())

    println(calcularMedia(10.0, 20.0))
}

data class Point (val x: Int, val y: Int)
fun Point.move(d: Dir) = Point(x + d.delta.x, y + d.delta.y)

enum class Dir(val arrow: Char, val delta: Point) {
    UP('\u2191', Point(0, +1)),
    RIGHT('\u2192', Point(+1,0)),
    DOWN('\u2193', Point(0,-1)),
    LEFT('\u2190', Point(-1,0))
}

fun Dir.isGoingToRight(): Boolean { return this == Dir.RIGHT }
fun Dir.show(){
    println("$name: ($arrow) $delta")
}

fun Dir.reverse() = when (this) {
    Dir.UP -> Dir.DOWN
    Dir.RIGHT -> Dir.LEFT
    Dir.DOWN -> Dir.UP
    Dir.LEFT -> Dir.RIGHT
}

fun calcularMedia(a: Double, b: Double): Double {
    return (a + b) / 2
}