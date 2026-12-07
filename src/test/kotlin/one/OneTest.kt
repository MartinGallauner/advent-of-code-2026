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

    @Test
    fun test_most_common() {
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

        Assertions.assertEquals(setOf(76, 57, 43), mostCommon(ids).toSet())

    }

}