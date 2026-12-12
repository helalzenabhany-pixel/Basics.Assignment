package basics
fun main() {
    val count = readln().trim().toInt()
    val numbers = IntArray(count) { readln().trim().toInt() }
    countGeneral(numbers)
}

fun countGeneral(numbers: IntArray) {
    val counts = LinkedHashMap<Int, Int>()
    for (num in numbers) {
        counts[num] = (counts[num] ?: 0) + 1
    }
    for ((key, value) in counts) {
        println("$key->$value")
    }
}