@file:Import("../Utils.kt")

import kotlin.collections.forEach
import kotlin.math.absoluteValue


// Run: ./run.sh DAY [test]
val dir = __FILE__.parentFile.path
val input = readInput(dir, args)

fun toHeatMap(lines: List<String>): HashMap<Int, Int> {
    val intLines = lines.map { line -> line.toIntOrNull() }
    val map = HashMap<Int, Int>()
    intLines.filterNotNull().forEach { intLine ->
        if (map[intLine] != null) {
            map[intLine] = map[intLine]?.plus(1) ?: -1
        } else {
            map[intLine] = 1
        }
    }

    return map
}

fun part1(lines: List<String>): Int {
    val map = toHeatMap(lines)
    val three = map.toList().sortedByDescending { (_, value) -> value.absoluteValue }.subList(0, 3)
    var value = 1
    println(three)
    three.forEach {
        value = value.times(it.first)
    }
    return value
}

fun part2(lines: List<String>): Any {
    val map = toHeatMap(lines)
    val threeSmallest = map.toList().sortedByDescending { (_, value) -> value.absoluteValue }.subList(map.size - 3, map.size)
    var value = 1
    println(threeSmallest)
    threeSmallest.forEach {
        value = value.times(it.first)
    }
    return value
}

timed("Part 1") { part1(input) }
timed("Part 2") { part2(input) }
Unit
