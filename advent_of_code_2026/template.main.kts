@file:Import("../Utils.kt")

// Run: ./run.sh DAY [test]
val dir = __FILE__.parentFile.path
val input = readInput(dir, args)

fun part1(lines: List<String>): Any {
    return lines.size
}

fun part2(lines: List<String>): Any {
    return 0
}

timed("Part 1") { part1(input) }
timed("Part 2") { part2(input) }
Unit
