package day2.part2

import java.io.File

val invalidIds: MutableList<String> = mutableListOf()
var invalidIdSum: Long = 0

fun main() {
    val input = File("./src/day2/input.txt").readText()
    input.split(',').forEach {
        val split = it.split('-')
        if (split.size != 2)
            throw IllegalStateException("range that does not contain exactly 2 parts detected!")

        processRange(LongRange(split[0].toLong(), split[1].toLong()))
    }
    println(invalidIds)
    println(invalidIdSum)
}

fun processRange(range: LongRange) {
    range
        .map { it.toString() }
        .forEach {
            val middle = it.length / 2
            val firstHalf = it.subSequence(0, middle)

            val word = it
            if (getAllSubStringsOf(firstHalf.toString()).any { subStringRepeatsInWord(word, it) }) {
                invalidIds.add(it)
                invalidIdSum += it.toLong()
            }
        }

}

fun getAllSubStringsOf(word: String): List<String> {
    val subStrings: MutableList<String> = mutableListOf()

    for (i in word.indices) {
        subStrings.add(word.subSequence(0, i + 1).toString())
    }

    return subStrings
}

fun subStringRepeatsInWord(word: String, subString: String): Boolean {
    val n = subString.length

    for (i in 0..<word.length step n) {
        if (i + n > word.length)
            return false
        val s = word.subSequence(i, i + n)
        if (s != subString)
            return false
    }

    return true
}