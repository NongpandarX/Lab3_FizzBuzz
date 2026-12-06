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
    }

    @Test
    void testFizzMultiplesOf3() {
        assertEquals("Fizz", FizzBuzz.convert(3));
        assertEquals("Fizz", FizzBuzz.convert(6));
        assertEquals("Fizz", FizzBuzz.convert(9));
        assertEquals("Fizz", FizzBuzz.convert(99));
    }

    @Test
    void testGenerate1To100() {
        String[] result = FizzBuzz.generate1To100();
        assertEquals(100, result.length);
        assertEquals("1", result[0]);
        assertEquals("2", result[1]);
        assertEquals("Fizz", result[2]);
        assertEquals("98", result[97]);
        assertEquals("Fizz", result[98]);
    }

    @Test
    void testBuzzMultiplesOf5() {
        assertEquals("Buzz", FizzBuzz.convert(5));
        assertEquals("Buzz", FizzBuzz.convert(10));
        assertEquals("Buzz", FizzBuzz.convert(20));
    }
}
