package basics

fun main() {
    val scores = getStudentScores()
    val bestScore = getBestScore(scores)
    assignGrades(scores, bestScore)
}

fun getStudentScores(): MutableList<Int> {
    print("How many scores you want to enter? ")
    val length = readln().trim().toInt()
    val scores = mutableListOf<Int>()
    for (i in 1..length) {
        val score = readln().trim().toInt()
        scores.add(score)
    }
    return scores
}

fun getBestScore(scores: MutableList<Int>): Int {
    var bestScore = scores[0]
    for (score in scores) {
        if (score > bestScore) bestScore = score
    }
    return bestScore
}

fun assignGrades(scores: MutableList<Int>, bestScore: Int) {
    for (i in scores.indices) {
        val score = scores[i]
        val grade = when {
            score >= bestScore - 10 -> 'A'
            score >= bestScore - 20 -> 'B'
            score >= bestScore - 30 -> 'C'
            score >= bestScore - 40 -> 'D'
            else -> 'F'
        }
        println("Student ${i + 1} score is $score and grade is $grade")
    }
}
