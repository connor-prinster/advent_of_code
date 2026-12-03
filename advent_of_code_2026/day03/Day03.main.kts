@file:Import("../Utils.kt")

// Run: ./run.sh DAY [test]
val dir = __FILE__.parentFile.path
val input = readInput(dir, args)

fun isTree(x: Int, y: Int, cell: Char): Boolean {
    val foundTree = cell == '#'
//    if (foundTree) {
//        println("Found tree at ($x, $y)")
//    }
    return foundTree
}
// 1
//#...#
//.....
//.....
//.....
//#...#

// 2
//#..#
//.##.
//.##.
//#..#

// 5
//#.#.#
//.....
//#.#.#
//.....
//#.#.#

fun printCell(x: Int, y: Int): String {
    return "($x, $y)"
}

fun part1(graph: List<String>): Any {
    val width = graph.first().length
    val height = graph.size

    var sideLength = 1

    var squareCount = 0
    while (sideLength < width) {
        for (row in graph.indices) {
            for (column in graph[row].indices) {
                if (row + sideLength >= width || column + sideLength >= height) {
                    break
                }

                val topLeft = graph[row][column]
                val topRight = graph[row + sideLength][column]
                val bottomLeft = graph[row][column + sideLength]
                val bottomRight = graph[row + sideLength][column + sideLength]

                if (
                    isTree(row, column, topLeft) &&
                    isTree(row + sideLength, column, topRight) &&
                    isTree(row, column + sideLength, bottomLeft) &&
                    isTree(row + sideLength, column + sideLength, bottomRight)
                ) {
                    println("Found cell " +
                            "${printCell(row, column)} - " +
                            "${printCell(row + sideLength, column)} - " +
                            "${printCell(row, column + sideLength)} - " +
                            "${printCell(row + sideLength, column + sideLength)}")
                    squareCount++
                }
            }
        }

        sideLength++
    }

    return squareCount
}

fun part2(graph: List<String>): Any {
    return 0
}

timed("Part 1") { part1(input) }
timed("Part 2") { part2(input) }
Unit
