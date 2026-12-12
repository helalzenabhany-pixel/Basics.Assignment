fun main() {

    val num = intArrayOf(8 ,0 ,1 ,5)
}

fun containsValue(numbers: IntArray, target: Int) {

    for (number in numbers) {
        if (number == target) {
            println("Yes")
            return
        }
    }
    println("No")


}

fun containsValueWithBuiltInFunc(numbers: IntArray, target: Int) {
    if (numbers.contains(target)) {
        println("Yes")
    } else {
        println("No")
    }
}