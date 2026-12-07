package one

import com.martingallauner.one.mostCommonProduct
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class OneTest {

    @Test
    fun test() {
        Assertions.assertEquals(27, mostCommonProduct(listOf(3,3,3)))
        Assertions.assertEquals(6, mostCommonProduct(listOf(1,2,3)))
    }

}