@file:Import("../Utils.kt")

// Run: ./run.sh DAY [test]
val dir = __FILE__.parentFile.path
val input = readInput(dir, args)

data class Button(
    val a: String,
    val b: String,
    val operation: String
) {
    fun stringify(): String {
        return when (operation) {
            "" -> {
                "[$a]"
            }
            "->" -> {
                "[$a->$b]"
            }
            "*", "/" -> {
                "[$operation$a]"
            }
            else -> {
                "[$operation]"
            }
        }
    }
}

fun append(existing: String, a: String): String {
    return if (existing == "0") {
        a
    } else {
        existing + a
    }
}

fun multiply(existing: String, a: String): String {
    return ((existing.toIntOrNull() ?: 0) * (a.toIntOrNull() ?: 0)).toString()
}

fun divide(existing: String, a: String): String {
    return ((existing.toIntOrNull() ?: 0).div(a.toInt())).toString()
}

fun replace(existing: String, a: String, b: String): String {
    return existing.replace(oldChar = a.toCharArray().first(), newChar = b.toCharArray().first())
}

fun toOct(existing: String): String {
    val int = existing.toIntOrNull() ?: 0
    var octal = ""
    var remainder: Int?
    var divided = int
    while (divided != 0) {
        remainder = divided % 8
        octal += remainder
        divided /= 8
    }
    return octal.reversed()
}

fun backspace(existing: String): String {
    return if (existing.length <= 1) {
        "0"
    } else {
        existing.dropLast(1)
    }
}

fun assignButtons(buttonString: String): List<Button> {
    val buttonList = buttonString.split(" ").map { button ->
        button.removePrefix("[").removeSuffix("]")
    }.map { text ->
        if (text.contains("*")) {
            Button(
                a = text[1].toString(),
                b = "",
                operation = "*"
            )
        } else if (text.contains("/")) {
            Button(
                a = text[1].toString(),
                b = "",
                operation = "/"
            )
        } else if (text.contains("->")) {
            val split = text.split("->")
            Button(
                a = split[0],
                b = split[1],
                operation = "->"
            )
        } else if (text == "oct") {
            Button(
                a = "",
                b = "",
                operation = "oct"
            )
        } else if (text == "bksp") {
            Button(
                a = "",
                b = "",
                operation = "bksp"
            )
        } else {
            Button(
                a = text,
                b = "",
                operation = ""
            )
        }
    }

    return buttonList
}

fun <T> List<T>.combinationsWithRepetition(maxSize: Int): List<List<T>> {
    val result = mutableListOf<List<T>>()

    fun backtrack(startIndex: Int, current: MutableList<T>) {
        // Add every non-empty combination up to maxSize
        if (current.isNotEmpty()) {
            result.add(current.toList())
        }

        // Stop recursion once we hit the max size
        if (current.size == maxSize) return

        // Loop starting from startIndex (not startIndex + 1) to allow repeats
        for (i in startIndex until this.size) {
            current.add(this[i])
            backtrack(i, current)
            current.removeAt(current.lastIndex) // Backtrack
        }
    }

    backtrack(0, mutableListOf())
    return result
}

fun <T> List<T>.permutationsWithRepetition(maxSize: Int): List<List<T>> {
    if (maxSize <= 0 || isEmpty()) return emptyList()

    val result = mutableListOf<List<T>>()

    fun backtrack(current: List<T>) {
        if (current.isNotEmpty()) {
            result.add(current)
        }
        if (current.size == maxSize) return

        for (item in this) {
            backtrack(current + item)
        }
    }

    backtrack(emptyList())
    return result
}

fun performOperations(buttons: List<Button>): String {
    var result = "0"
    buttons.forEach { button ->
//        print(button.stringify())
        result = when(button.operation) {
            "*" -> multiply(existing = result, a = button.a)
            "/" -> divide(existing = result, a = button.a)
            "->" -> replace(existing = result, a = button.a, b = button.b)
            "oct" -> toOct(existing = result)
            "bksp" -> backspace(existing = result)
            else -> append(existing = result, a = button.a)
        }
    }
//    println(" = $result")

    return result
}

fun part1(lines: List<String>): Any {
    lines.forEach { buttonList ->
        val resultList: MutableList<String> = mutableListOf()
        val buttons = assignButtons(buttonList)
        val combinations = buttons.permutationsWithRepetition(3)
        combinations.forEach { combination ->
            resultList.add(performOperations(combination))
        }
        val distinct = resultList.distinct().map { it.toIntOrNull() ?: 0 }.sorted()

        var sum = 0
        distinct.forEach { num ->
            sum += num
        }
        println(sum)
    }
    return lines.size
}

fun part2(lines: List<String>): Any {
    return 0
}

timed("Part 1") { part1(input) }
timed("Part 2") { part2(input) }
Unit
