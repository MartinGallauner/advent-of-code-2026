package one

import com.martingallauner.one.mostCommon
import com.martingallauner.one.mostCommonProduct
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class OneTest {

    @Test
    fun test() {
        Assertions.assertEquals(27, mostCommonProduct(listOf(3, 3, 3)))
        Assertions.assertEquals(6, mostCommonProduct(listOf(1, 2, 3)))
    }

    val ids = """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
        """.trimIndent().lines().map { it.toInt() }

    @Test
    fun test_most_common() {
        Assertions.assertEquals(setOf(76, 57, 43), mostCommon(ids).toSet())
    }

    @Test
    fun test_product_of_most_common() {
        Assertions.assertEquals(186276, mostCommonProduct(ids))
    }

    @Test
    fun puzzle() {
        val puzzleInput =
            object {}.javaClass.getResource("/one.txt")!!.readText().trimIndent().lines().map { it.toInt() }

        Assertions.assertEquals(82169685, mostCommonProduct(puzzleInput))
    }


}