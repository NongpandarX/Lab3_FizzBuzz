import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FizzTest {

    @Test
    void testAllMultiplesOf3From1To100() {
        for (int n = 3; n <= 100; n += 3) {
            assertTrue(Fizz.isFizz(n));
        }
    }

    @Test
    void testAllNonMultiplesOf3From1To100() {
        for (int n = 1; n <= 100; n++) {
            if (n % 3 != 0) {
                assertFalse(Fizz.isFizz(n));
            }
        }
    }

    @Test
    void testBoundaryNumbers1To100() {
        assertFalse(Fizz.isFizz(1));
        assertTrue(Fizz.isFizz(3));
        assertTrue(Fizz.isFizz(99));
        assertFalse(Fizz.isFizz(100));
    }

    @Test
    void testCountOfFizzIn1To100() {
        int count = 0;
        for (int n = 1; n <= 100; n++) {
            if (Fizz.isFizz(n)) {
                count++;
            }
        }
        assertEquals(33, count);
    }
}
