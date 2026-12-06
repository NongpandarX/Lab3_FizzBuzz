import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FizzTest {

    @Test
    void testMultiplesOf3AreFizz() {
        assertTrue(Fizz.isFizz(3));
        assertTrue(Fizz.isFizz(6));
        assertTrue(Fizz.isFizz(9));
        assertTrue(Fizz.isFizz(99));
    }

    @Test
    void testOtherNumbersAreNotFizz() {
        assertFalse(Fizz.isFizz(1));
        assertFalse(Fizz.isFizz(2));
        assertFalse(Fizz.isFizz(4));
        assertFalse(Fizz.isFizz(98));
    }
}
