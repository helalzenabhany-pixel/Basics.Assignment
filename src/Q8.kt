package basics
fun main() {
    val count = readln().trim().toInt()
    val numbers = IntArray(count) { readln().trim().toInt() }
    getDistinctNumbers(numbers)
}
fun getDistinctNumbers(numbers: IntArray) {
    val distinct = numbers.distinct()
    println("The number of distinct numbers is ${distinct.size}")
    println("The distinct numbers are: ${distinct.joinToString(" ")}")
}