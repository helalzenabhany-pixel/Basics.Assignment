package basics
fun main() {
    val count = readln().trim().toInt()
    val numbers = IntArray(count) { readln().trim().toInt() }
    reverseArray(numbers)
}

fun reverseArray(numbers: IntArray) {
    println(numbers.reversed().joinToString(" "))
}
