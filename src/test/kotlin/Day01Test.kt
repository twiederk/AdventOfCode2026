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

    @Test
    fun multiply_highest_ids() {
        // arrange
        val data = mapOf(
            20 to 5,
            19 to 2,
            10 to 4,
            100 to 2,
            5 to 3,
            7 to 1,
        )

        // act
        val result = Day01().multiplyHighestIds(data)

        // assert
        assertThat(result).isEqualTo(1000L)
    }

    @Test
    fun solve_part1() {
        // arrange
        val data = Day01().readData("Day01_TestData.txt")

        // act
        val result = Day01().part1(data)

        // assert
        assertThat(result).isEqualTo(186276L)
    }

    @Test
    fun solve_part2() {
        // arrange
        val data = Day01().readData("Day01_TestData.txt")

        // act
        val result = Day01().part2(data)

        // assert
        assertThat(result).isEqualTo(193050L)
    }

    @Test
    fun multiply_lowest_ids() {
        // arrange
        val data = mapOf(
            20 to 5,
            19 to 20,
            10 to 4,
            100 to 21,
            5 to 1,
            7 to 30,
        )

        // act
        val result = Day01().multiplyLowestIds(data)

        // assert
        assertThat(result).isEqualTo(1000L)
    }

}