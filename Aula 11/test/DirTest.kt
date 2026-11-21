import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DirTest {
    @Test
    fun doTest() {
        val nextDir = Dir.UP.reverse()
        assertEquals(Dir.DOWN, nextDir)
    }

    @Test
    fun shouldFail() {
       // assertTrue(false)
    }
}