package basics
fun main() {
    val count = readln().trim().toInt()
    val numbers = IntArray(count) { readln().trim().toInt() }
    val sorted = selectionSort(numbers)
    println(sorted.contentToString())
}

fun selectionSort(numbers: IntArray): IntArray {
    for (i in 0 until numbers.size - 1) {
        var minIndex = i
        for (j in i + 1 until numbers.size) {
            if (numbers[j] < numbers[minIndex]) minIndex = j
        }
        val temp = numbers[i]
        numbers[i] = numbers[minIndex]
        numbers[minIndex] = temp
    }
    return numbers
}