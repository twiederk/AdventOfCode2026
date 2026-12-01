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
}