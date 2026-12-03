@file:Import("../Utils.kt")

import kotlin.math.absoluteValue
import kotlin.text.forEach


// Run: ./run.sh DAY [test]
val dir = __FILE__.parentFile.path
val input = readInput(dir, args)

fun initialPath(): String {
    return "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv"
}

fun appendToPath(currentPath: String): String {
    return currentPath + initialPath()
}

fun printPathAndSpot(path: String, currentIndex: Int) {
    println(path)
    path.forEachIndexed { index, ch ->
        if (currentIndex == index) {
            print("^")
        } else {
            print(" ")
        }
    }
    println()
}
fun calculateDistance(program: String): Int {
    //println("-------\nStart Program ${idx + 1}\n-------")
    var path = initialPath()
    var journeyLength = 0
    var startIndex = 0
    //println("Program: $program")
    program.forEach { letter ->
        var currentIndex = startIndex + 1
        var foundLetter = false
        while (!foundLetter) {
            if (path.length <= currentIndex) {
                path = appendToPath(path)
            }
            if (path[currentIndex] == letter) {
                val distance = currentIndex - startIndex
                startIndex = currentIndex
                foundLetter = true
                journeyLength += distance
                //printPathAndSpot(path, currentIndex)
                //println("robot travels distance $distance to the next $letter waypoint")
                //println()
            } else {
                currentIndex++
            }
        }
    }

    return journeyLength
}
fun calculateDistances(lines: List<String>): List<Int> {
    val journeyLengths = mutableListOf<Int>()
    lines.forEachIndexed { _, program ->
        journeyLengths += calculateDistance(program)
    }
    return journeyLengths
}

fun part1(lines: List<String>): Any {
    return calculateDistances(lines)
}

fun charToInt(char: Char): Int {
    return when (char) {
        'r' -> 1
        'o' -> 2
        'y' -> 3
        'g' -> 4
        'b' -> 5
        else -> 6
    }
}

fun findInitialStart(program: String): Pair<String, String> {
    var biggest = program[0]
    for(char in program) {
        if(charToInt(char) < charToInt(biggest)) {
            biggest = char
        }
    }
    val idxToRemove = program.indexOfFirst { it == biggest }
    val removedFirstProgram = removeAtIndex(idxToRemove, program)
    return Pair(biggest.toString(), removedFirstProgram )
}

fun distanceBetween(char1: Char, char2: Char): Int {
    val dist = if (char1 == char2) {
        6
    } else {
        (charToInt(char1) - charToInt(char2)).absoluteValue
    }

//    println("The distance between $char1 and $char2 is $dist")
    return dist
}

fun removeAtIndex(index: Int, string: String): String {
    val sb = StringBuilder(string)
    sb.deleteAt(index)
    return sb.toString()
}

fun findNextBiggestDistance(reorderedProgram: String, remainingLetters: String, nextLetter: Char): Pair<String, String> {
    var biggestLetter: Pair<Char, Int> = Pair(' ', -1)
    for (letter in remainingLetters) {
        val distanceBetween = distanceBetween(letter, nextLetter)
        if (biggestLetter.second < distanceBetween) {
            biggestLetter = Pair(letter, distanceBetween)
        }
    }
    val idxOfBiggest = remainingLetters.indexOfFirst { it == biggestLetter.first }
//    println("The biggest distance to $nextLetter is ${biggestLetter.first} at index $idxOfBiggest")
    val actualRemaining = removeAtIndex(idxOfBiggest, remainingLetters)
//    println("After removing ${biggestLetter.first} at index $idxOfBiggest -> $actualRemaining")
    val newProgram = reorderedProgram + biggestLetter.first
    return Pair(newProgram, actualRemaining)
}


fun part2(lines: List<String>): List<Int> {
    val distances: MutableList<Int> = mutableListOf()
    lines.forEach { program ->
        val initialResult = findInitialStart(program)
        var remainingLetters = initialResult.second
        var reorderedProgram = initialResult.first
        var nextLetter = initialResult.first.toCharArray().first()

//        println("Start analysis of program with reordered: $reorderedProgram -- remaining: $remainingLetters -- nextLetter: $nextLetter")

        while (remainingLetters.isNotEmpty()) {
            val biggestResult = findNextBiggestDistance(reorderedProgram = reorderedProgram, remainingLetters = remainingLetters, nextLetter = nextLetter)
            reorderedProgram = biggestResult.first
            remainingLetters = biggestResult.second
            nextLetter = reorderedProgram[0]
        }
        val distance = calculateDistance(reorderedProgram)
//        println("Reordered \"$program\" to \"$reorderedProgram\" for a total of $distance")
        distances.add(distance)
    }
    return distances
}

timed("Part 1") { part1(input) }
timed("Part 2") { part2(input) }
Unit
