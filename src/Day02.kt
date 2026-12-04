import java.util.Deque

fun main() {
    fun part1(input: List<String>): Int {
        val inputChars = input[0].toCharArray()
        val waypoints = "roygbv".toCharArray()

        var previousIndex = 0

        return inputChars.fold(0) { acc, ch ->
            val nextIndex = waypoints.indexOf(ch)
            val result = distanceFromPrevious(nextIndex, previousIndex)
            previousIndex = nextIndex
            acc + result
        }
    }

    fun part2(input: List<String>): Int {
        val inputChars =
            input[0]
                .toCharArray()
                .toList()
                .groupingBy { it }
                .eachCount()
                .toMutableMap()

        val waypoints = "roygbv".toCharArray()
        var previousIndex = 0
        var distance = 0

        while (inputChars.isNotEmpty()) {
            val bestChar = inputChars.maxBy { distanceFromPrevious(waypoints.indexOf(it.key), previousIndex) }
            val currentIndex = waypoints.indexOf(bestChar.key)
            val bestDistance = distanceFromPrevious(currentIndex, previousIndex)
            distance += bestDistance + (bestChar.value - 1) * 6
            inputChars.remove(bestChar.key)
            previousIndex = currentIndex
        }

        return distance
    }

    println(part1(listOf("obbvb")))

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day02_test")
    part2(input).println()
    // part2(input).println()
}

fun distanceFromPrevious(index: Int, previousIndex: Int): Int {
    return if (index > previousIndex) {
        index - previousIndex
    } else {
        index - previousIndex + 6
    }
}
