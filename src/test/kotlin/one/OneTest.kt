package one

import com.martingallauner.one.mostCommonProduct
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class OneTest {

    @Test
    fun test() {

        Assertions.assertEquals(9, mostCommonProduct(listOf(3,3,3)))
    }

}