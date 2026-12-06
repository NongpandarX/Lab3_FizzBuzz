import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    @Test
    void testNormalNumbers() {
        assertEquals("1", FizzBuzz.convert(1));
        assertEquals("2", FizzBuzz.convert(2));
        assertEquals("4", FizzBuzz.convert(4));
        assertEquals("7", FizzBuzz.convert(7));
        assertEquals("98", FizzBuzz.convert(98));
        assertEquals("100", FizzBuzz.convert(100));
    }

    @Test
    void testFizzMultiplesOf3From1To100() {
        for (int n = 3; n <= 100; n += 3) {
            assertEquals("Fizz", FizzBuzz.convert(n));
        }
    }

    @Test
    void testGenerate1To100() {
        String[] result = FizzBuzz.generate1To100();
        assertEquals(100, result.length);
        int fizzCount = 0;
        for (int n = 1; n <= 100; n++) {
            if (n % 3 == 0) {
                assertEquals("Fizz", result[n - 1]);
                fizzCount++;
            } else {
                assertEquals(String.valueOf(n), result[n - 1]);
            }
        }
        assertEquals(33, fizzCount);
    }
}
