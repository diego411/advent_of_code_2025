package day1.part2

import java.io.File

const val DEBUG = false
const val CLICKS_FOR_FULL_ROTATIONS = 100

var dialIndex: Int = 50
var numberOfZeros = 0

fun main() {
    File("./src/day1/input.txt").readLines().forEach {
        processLine(it)
    }
    println("password $numberOfZeros")
}

fun processLine(line: String) {
    if (line.isBlank())
        return

    val dialIndexBeforeUpdate = dialIndex

    val direction: Char = line[0]
    val numberOfClicks: String = line.drop(1)

    updateDial(direction, numberOfClicks.toInt())

//    if (dialIndex == 0)
//        numberOfZeros += 1
}

fun updateDial(direction: Char, numberOfClicks: Int) {
    if (DEBUG)
        println("current index: $dialIndex\nmoving: $direction\nclicks: $numberOfClicks")

    // full rotations don't change the index
    // this is always smaller than 100
    val relevantClicks = numberOfClicks % CLICKS_FOR_FULL_ROTATIONS
    numberOfZeros += numberOfClicks / CLICKS_FOR_FULL_ROTATIONS
    if (direction == 'R') {
        val updatedIndex = dialIndex + relevantClicks
        if (updatedIndex > 99)
            numberOfZeros += 1
        dialIndex = if (updatedIndex <= 99) updatedIndex else updatedIndex - 100
    } else if (direction == 'L') {
        val updatedIndex = dialIndex - relevantClicks
        if (updatedIndex <= 0 && dialIndex != 0)
            numberOfZeros += 1
        dialIndex = if (updatedIndex >= 0) updatedIndex else updatedIndex + 100
    }
}
