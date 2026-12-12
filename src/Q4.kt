package basics
fun calculateEven(numbers: IntArray): Int {
    return numbers.filter { it % 2 == 0 }.sum()
}

fun main() {
    println(calculateEven(intArrayOf(1, 4, 2, 5, -1, 8)))
}