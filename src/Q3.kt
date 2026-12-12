package basics

fun main() {
    val numbers = intArrayOf(8, 0, 1, 5)
    val value = readln().toInt()
    containsValue(numbers, value)
}

fun containsValue(numbers: IntArray, value: Int){
    println(if (numbers.contains(value)) "Yes" else "No")
}