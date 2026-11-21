import org.junit.jupiter.api.AfterAll
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.TestInstance
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Ignore
import kotlin.test.Test
import kotlin.test.assertEquals

//esta anotação só é precisa por causa do BeforeAll e do AfterAll
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class MediaTest {

    @BeforeAll
    fun init() {
        println("before all tests")
    }

    @AfterAll
    fun destroy() {
        println("after all tests")
    }

    @BeforeTest
    fun before() {
        println("before a test")
    }
    @AfterTest
    fun after() {
        println("after a test")
    }

    @DisplayName("Teste 1")
    @Test
    fun testMediaValues() {
        println("test 1")
        //setup
        val a = 10.0
        val b = 20.0
        //invocar
        val media = Media(a, b)
        val resultado = media.calcMedia()

        //validar
        assertEquals(15.0, resultado)
    }

    @Ignore
    @Test
    fun testMedia2(){
        println("test 2")
        //setup
        val a = 5.0
        val b = 5.0
        //invocar
        val media = Media(a, b)
        val resultado = media.calcMedia()

        //validar
        assertEquals(5.0, resultado)

    }
    /*@Test
    fun deveCalcularMediaCorretamente() {
        val resultado = calcularMedia(10.0, 20.0)

        assertEquals(15.0, resultado)
    }

    @Test
    fun mediaDe10E20DeveSer15() {

        // Preparar
        val nota1 = 10.0
        val nota2 = 20.0

        // Executar
        val resultado = calcularMedia(nota1, nota2)

        // Verificar
        assertEquals(15.0, resultado)
    }*/
}

