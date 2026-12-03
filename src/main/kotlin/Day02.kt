class Day02 {
    fun readData(fileName: String): String {
        return Resources.resourceAsText(fileName).trim()
    }

    fun calculateDistance(program: String): Long {
        var currentWaypoint = 'r'
        var distance = 0L

        for (destination in program) {
            distance += travelCosts.getValue("$currentWaypoint$destination")
            currentWaypoint = destination
        }

        return distance
    }

    fun part1(program: String): Long {
        return calculateDistance(program)
    }

    fun sortProgram(program: String): String {
        val colorCounts = program.groupingBy { it }.eachCount().toMutableMap()
        var currentWaypoint = 'r'

        return buildString {
            while (colorCounts.isNotEmpty()) {
                val destination = colorCounts.keys.maxBy {
                    travelCosts.getValue("$currentWaypoint$it")
                }
                repeat(colorCounts.getValue(destination)) {
                    append(destination)
                }
                colorCounts.remove(destination)
                currentWaypoint = destination
            }
        }
    }

    fun part2(program: String): Long {
        return part1(sortProgram(program))
    }

    companion object {
        val travelCosts: Map<String, Int> = mapOf(
            "rr" to 6, "ro" to 1, "ry" to 2, "rg" to 3, "rb" to 4, "rv" to 5,
            "or" to 5, "oo" to 6, "oy" to 1, "og" to 2, "ob" to 3, "ov" to 4,
            "yr" to 4, "yo" to 5, "yy" to 6, "yg" to 1, "yb" to 2, "yv" to 3,
            "gr" to 3, "go" to 4, "gy" to 5, "gg" to 6, "gb" to 1, "gv" to 2,
            "br" to 2, "bo" to 3, "by" to 4, "bg" to 5, "bb" to 6, "bv" to 1,
            "vr" to 1, "vo" to 2, "vy" to 3, "vg" to 4, "vb" to 5, "vv" to 6,
        )
    }
}


fun main() {
    val day02 = Day02()
    val program = day02.readData("Day02_InputData.txt")

    val resultPart1 = day02.part1(program)
    println("Day02 - Part1: $resultPart1")

    val resultPart2 = day02.part2(program)
    println("Day02 - Part2: $resultPart2")
}