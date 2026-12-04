fun main() {
    fun part1(input: List<String>): Int {
        return input
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .reduce(Math::multiplyExact)

    }

    fun part2(input: List<String>): Int {
        return input
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
            .reduce(Math::multiplyExact)
    }

    // Test if implementation meets criteria from the description, like:
    check(part1(listOf("57",
        "57",
        "55",
        "57",
        "76",
        "78",
        "57",
        "45",
        "43",
        "78",
        "43",
        "76",
        "43",
        "78",
        "57",
        "45",
        "57",
        "76",
        "43",
        "43",
        "76")) == 186276)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01_test")
    part1(input).println()
    part2(input).println()
}
