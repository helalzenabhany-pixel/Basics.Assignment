package basics
fun main() {
    analyzeScores(intArrayOf(8, 5, 1, 3))
}

fun analyzeScores(scores: IntArray) {
    val avg = scores.average()
    val above = scores.count { it > avg }
    val below = scores.count { it < avg }
    val equal = scores.count { it.toDouble() == avg }
    println("Above average: $above")
    println("Below average: $below")
    println("Equal average: $equal")
}
