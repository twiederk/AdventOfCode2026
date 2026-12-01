class Day01 {

    fun readData(fileName: String): List<Int> {
        return Resources.resourceAsListOfInt(fileName)
    }

    fun buildBuckets(data: List<Int>): Map<Int, Int> {
        val buckets = mutableMapOf<Int, Int>()
        for (element in data) {
            buckets[element] = (buckets[element] ?: 0) + 1
        }
        return buckets
    }

    fun multiplyHighestIds(data: Map<Int, Int>): Long {
        return data.entries
            .sortedByDescending { it.value }
            .take(3)
            .fold(1L) { product, entry -> product * entry.key }
    }

    fun part1(data: List<Int>): Long {
        val buckets = buildBuckets(data)
        val result = multiplyHighestIds(buckets)
        return result
    }

    fun multiplyLowestIds(data: Map<Int, Int>): Long {
        return data.entries
            .sortedBy { it.value }
            .take(3)
            .fold(1L) { product, entry -> product * entry.key }
    }

    fun part2(data: List<Int>): Long {
        val buckets = buildBuckets(data)
        val result = multiplyLowestIds(buckets)
        return result
    }

}

fun main() {
    val day01 = Day01()
    val data = day01.readData("Day01_InputData.txt")

    val resultPart1 = day01.part1(data)
    println("Day01 - Part1: $resultPart1")

    val resultPart2 = day01.part2(data)
    println("Day01 - Part2: $resultPart2")
}