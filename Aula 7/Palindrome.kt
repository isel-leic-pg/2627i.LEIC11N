fun isPalindrome(name: String): Boolean {
    return name == name.reversed()
}

fun main() {
    //println(listOf("ana","outro","omo").filter{it == it.reversed()})
    println(listOf("ana", "outro", "omo").filter { isPalindrome(it) }) //[ana, omo]

}