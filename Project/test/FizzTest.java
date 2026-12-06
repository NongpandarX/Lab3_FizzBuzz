import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FizzTest {

    @Test
    void testIsFizz() {
        assertTrue(Fizz.isFizz(3));
        assertTrue(Fizz.isFizz(6));
        assertTrue(Fizz.isFizz(9));
        assertTrue(Fizz.isFizz(99));
    }

    @Test
    void testNotFizz() {
        assertFalse(Fizz.isFizz(1));
        assertFalse(Fizz.isFizz(2));
        assertFalse(Fizz.isFizz(4));
        assertFalse(Fizz.isFizz(98));
    }

    @Test
    void testConvert() {
        assertEquals("1", Fizz.convert(1));
        assertEquals("2", Fizz.convert(2));
        assertEquals("Fizz", Fizz.convert(3));
        assertEquals("4", Fizz.convert(4));
        assertEquals("Fizz", Fizz.convert(6));
        assertEquals("Fizz", Fizz.convert(99));
    }
}
