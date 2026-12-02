// Shared helpers. Pulled into each day via @file:Import("../Utils.kt")
import java.io.File

/** Reads input.txt (or test_input.txt when run with `test`) from the script's directory. */
fun readInput(dir: String, args: Array<String>): List<String> {
    val name = if (args.contains("test")) "test_input.txt" else "input.txt"
    val file = File(dir, name)
    require(file.exists()) { "Missing ${file.path}" }
    return file.readLines().dropLastWhile { it.isBlank() }
}

fun <T> timed(label: String, block: () -> T): T {
    val start = System.nanoTime()
    val result = block()
    val ms = (System.nanoTime() - start) / 1_000_000.0
    println("$label: $result  (${"%.1f".format(ms)} ms)")
    return result
}

fun String.ints(): List<Int> = Regex("-?\\d+").findAll(this).map { it.value.toInt() }.toList()
fun String.longs(): List<Long> = Regex("-?\\d+").findAll(this).map { it.value.toLong() }.toList()

data class Point(val r: Int, val c: Int) {
    operator fun plus(o: Point) = Point(r + o.r, c + o.c)
    fun neighbors4() = listOf(Point(r - 1, c), Point(r + 1, c), Point(r, c - 1), Point(r, c + 1))
}

fun List<String>.grid(): Map<Point, Char> =
    flatMapIndexed { r, line -> line.mapIndexed { c, ch -> Point(r, c) to ch } }.toMap()
