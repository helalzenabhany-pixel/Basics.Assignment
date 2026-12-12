package basics

fun main() {
    val numbers = intArrayOf(1, 9,0, 5, 4, 2)
    println("Second smallest value in array is: ${getSecondSmallestWithBuiltInFun(numbers)}")
}

fun getSecondSmallest(numbers: IntArray): Int {
    val sorted = numbers.sorted()
    return sorted[1]
}

fun getSecondSmallestWithBuiltInFun(numbers: IntArray): Int {
    return numbers.sorted()[1]
}