import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day02Test {

    @Test
    fun read_data() {
        val result = Day02().readData("Day02_TestData.txt")

        assertThat(result).isEqualTo("obbvb")
    }

    @Test
    fun calculate_distance_for_program() {
        val result = Day02().calculateDistance("obbvb")

        assertThat(result).isEqualTo(16)
    }

    @Test
    fun calculate_distance_for_roygbv() {
        val result = Day02().calculateDistance("roygbv")

        assertThat(result).isEqualTo(11)
    }

    @Test
    fun calculate_distance_for_vbgyor() {
        val result = Day02().calculateDistance("vbgyor")

        assertThat(result).isEqualTo(30)
    }

    @Test
    fun calculate_distance_for_vvvvvv() {
        val result = Day02().calculateDistance("vvvvvv")

        assertThat(result).isEqualTo(35)
    }

    @Test
    fun travel_costs_cover_every_start_and_destination() {
        assertThat(Day02.travelCosts).containsExactlyInAnyOrderEntriesOf(
            mapOf(
                "rr" to 6, "ro" to 1, "ry" to 2, "rg" to 3, "rb" to 4, "rv" to 5,
                "or" to 5, "oo" to 6, "oy" to 1, "og" to 2, "ob" to 3, "ov" to 4,
                "yr" to 4, "yo" to 5, "yy" to 6, "yg" to 1, "yb" to 2, "yv" to 3,
                "gr" to 3, "go" to 4, "gy" to 5, "gg" to 6, "gb" to 1, "gv" to 2,
                "br" to 2, "bo" to 3, "by" to 4, "bg" to 5, "bb" to 6, "bv" to 1,
                "vr" to 1, "vo" to 2, "vy" to 3, "vg" to 4, "vb" to 5, "vv" to 6,
            )
        )
    }

    @Test
    fun sort_program_rybryb() {
        val result = Day02().sortProgram("rybryb")

        assertThat(result).isEqualTo("rrbbyy")
    }

    @Test
    fun sort_program_vrvbvg() {
        val result = Day02().sortProgram("vrvbvg")

        assertThat(result).isEqualTo("rvvvbg")
    }

    @Test
    fun solve_part2_for_rybryb() {
        val result = Day02().part2("rybryb")

        assertThat(result).isEqualTo(32)
    }

    @Test
    fun solve_part2_for_vrvbvg() {
        val result = Day02().part2("vrvbvg")

        assertThat(result).isEqualTo(33)
    }

    @Test
    fun solve_part2_for_groovyyoyo() {
        val result = Day02().part2("groovyyoyo")

        assertThat(result).isEqualTo(55)
    }

    @Test
    fun solve_part2_for_roygbvroygbvroygbv() {
        val result = Day02().part2("roygbvroygbvroygbv")

        assertThat(result).isEqualTo(103)
    }

    @Test
    fun sort_program_without_red_starts_with_furthest_color_from_red() {
        val result = Day02().sortProgram("oy")

        assertThat(result).isEqualTo("yo")
        assertThat(Day02().part2("oy")).isEqualTo(7)
    }

    @Test
    fun solve_part2_for_empty_program() {
        assertThat(Day02().sortProgram("")).isEmpty()
        assertThat(Day02().part2("")).isZero()
    }

    @Test
    fun solve_part1() {
        // arrange
        val program = Day02().readData("Day02_TestData.txt")

        // act
        val result = Day02().part1(program)

        // assert
        assertThat(result).isEqualTo(16)


    }
}