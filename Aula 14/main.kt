fun main() {

    val numbers = listOf(1,4,2,6)
    numbers.average() // média dos valores. Retorna um Double
    numbers.sum() // soma todos os valores
    numbers.count() //conta o número de elementos da lista. Retorna o size
    numbers.count { it > 2 } // conta os elementos que passarem a condição
    numbers.sumOf { it * 2 } //soma todos os valores produzidos pelo lambda
    numbers.max() //valor máximo
    numbers.min() //valor mínimo
    numbers.maxOrNull() //retorna o valor máximo, ou null se a lista estiver vazia
    numbers.maxOf { it * 2 } //valor máximo, de todos os valores produzidos pelo lambda

    //há algum elemento que obedece à condição ?
    numbers.any { it > 3 }    // true

    //todos os elementos obedecem à condição?
    numbers.all { it > 0 }    // true

    // nenhum elemento obedece à condição?
    numbers.none { it < 0 }   // true
    numbers.contains(5) // false
    5 in numbers //false

    numbers.first() //retorna o 1º elemento da lista
    numbers.first {it > 5} // retorna o 1º elemento que obedecer à condição, ou dá excepção (o programa termina) se não existir
    numbers.firstOrNull { it > 5 } // retorna o 1º elemento que obedecer à condição, ou null se não existir

    numbers.last() // retorna o último elemento da lista
    numbers.last { it > 5 } // retorna o último elemento que obedecer à condição, ou dá excepção (o programa termina) se não existir
    numbers.lastOrNull { it > 5 } // retorna o último elemento que obedecer à condição, ou null se não existir

    numbers.indexOf(3) // retorna o índice do elemento 3, ou -1 se não existir
    numbers.lastIndexOf(3) // retorna o índice da última ocorrência do elemento 3, ou -1 se não existir
    numbers.indexOfLast { it == 3 } // retorna o índice do último elemento que obedece à condição, ou -1 se não existir

    numbers.indexOfFirst { it == 3 } // retorna o índice do 1º elemento que obedecer à condição, ou -1 se não existir
    numbers.find { it == 3 } // retorna o 1º elemento que obedecer à condição, ou null se não existir

    //produz uma string a partir de todos os elementos, separados pelo caracter separador indicado
    println(numbers.joinToString(", ")) //1, 4, 2, 6

    (1..5).reduce { acc, i -> if (i % 2 == 0) acc else acc }

    val names: MutableList<String> = mutableListOf("ISEL", "LEIC", "IPL", "ISEL","ISEL")
    val list: List<String> = names // OK! MutableList<String> é uma List<String>
    names[0]= "Ana" //modifico o 1º elemento da mutableList
    println("lista: $list") //lista: [Ana, LEIC, IPL, ISEL, ISEL]
    //list[0]="Batatas" //list não é mutable, não posso modificar os elementos
    names.removeAll(listOf("ISEL")) //[Ana, LEIC, IPL]
    println("lista after removeAll: $names")

    val mutable = list.toMutableList()
    mutable.remove("1")

    names.add("I") //adiciona o elemento "I" (no fim da lista)
    names.add(1, "A") //adiciona o elemento "A" na posição 1. Não substitiu o elemento que estava na posição 1. Esse elemento e todos à sua direita, são deslocados 1 posição para a direita. Se a posição não existir, ocorre excepção

    names.remove("a") //remove o primeiro elemento "a" que encontrar. Retorna true se o elemento foi removido ou false, caso não exista
    names.removeAt(3) //remove o elemento que está na posição 3

    names[2]="Other"
    names.set(2, "Other") //modifica o elemento na posição 2 da lista. Dá excepção se a posição não existir

    val names1: List<String> = listOf()

    //listOf<Int>().max() // dá excepção

    println(numbers.joinToString ( ", ", "(", ")", 3, "e mais outros" ))
}

