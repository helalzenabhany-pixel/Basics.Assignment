package basics
fun main (){
    val numbers = listOf<Int>(8,0,1,5)
    println("Minimum value in array is :${getMinWithBuiltInFun(numbers)} ")
}

fun getMin(numbers: List<Int>):Int{
    var min = numbers[0]
    for (number in numbers)if (number <min)min = number
    return min

}
fun getMinWithBuiltInFun(numbers:List<Int>): Int {
    return numbers.min()
}