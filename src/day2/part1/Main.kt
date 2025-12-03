package day2.part1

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
        .filter { it.length % 2 == 0 }
        .forEach {
            val middle = it.length / 2
            val firstHalf = it.subSequence(0, middle)
            val secondHalf = it.subSequence(middle, it.length)

            if (firstHalf == secondHalf) {
                invalidIds.add(it)
                invalidIdSum += it.toLong()
            }
        }
}