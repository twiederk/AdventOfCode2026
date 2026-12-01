import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test


class Day01Test {

    @Test
    fun read_data() {

        // act
        val result = Day01().readData("Day01_TestData.txt")

        // assert
        assertThat(result).containsExactly(
            57,
            57,
            55,
            57,
            76,
            78,
            57,
            45,
            43,
            78,
            43,
            76,
            43,
            78,
            57,
            45,
            57,
            76,
            43,
            43,
            76,
        )
    }

    @Test
    fun build_buckets() {
        // arrange
        val data = listOf<Int>(1, 1, 1, 2, 2, 3)

        // act
        val result: Map<Int, Int> = Day01().buildBuckets(data)

        // assert
        assertThat(result).containsExactlyEntriesOf(
            mapOf(1 to 3, 2 to 2, 3 to 1)
        )
    }
}