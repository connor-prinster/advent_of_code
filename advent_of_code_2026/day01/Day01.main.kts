@file:Import("../Utils.kt")

import kotlin.collections.forEach
import kotlin.math.absoluteValue


// Run: ./run.sh DAY [test]
val dir = __FILE__.parentFile.path
val input = readInput(dir, args)

fun part1(lines: List<String>): Any {
    val intLines = lines.map { line -> line.toIntOrNull() }
    val map = HashMap<Int, Int>()
    intLines.filterNotNull().forEach { intLine ->
        if (map[intLine] != null) {
            map[intLine] = map[intLine]?.plus(1) ?: -1
        } else {
            map[intLine] = 1
        }
    }
    val three = map.toList().sortedByDescending { (_, value) -> value.absoluteValue }.subList(0, 3)
    var value = 1
    println(three)
    three.forEach {
        value = value.times(it.first)
    }
    return value
}

fun part2(lines: List<String>): Any {
    return 0
}

timed("Part 1") { part1(input) }
timed("Part 2") { part2(input) }
Unit
