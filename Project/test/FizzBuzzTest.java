import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void fifteenIsFizzBuzz() {
        assertEquals("FizzBuzz", fb.convert(15));
    }

    @Test
    void allMultiplesOf15UpTo100AreFizzBuzz() {
        int[] numbers = {15, 30, 45, 60, 75, 90};
        for (int n : numbers) {
            assertEquals("FizzBuzz", fb.convert(n), "ผิดที่เลข " + n);
        }
    }

    @Test
    void divisibleBy3OnlyIsNotFizzBuzz() {
        assertEquals("Fizz", fb.convert(3));
        assertEquals("Fizz", fb.convert(9));
    }

    @Test
    void divisibleBy5OnlyIsNotFizzBuzz() {
        assertEquals("Buzz", fb.convert(5));
        assertEquals("Buzz", fb.convert(10));
    }


    @Test
    void generatesExactly100Items() {
        assertEquals(100, fb.generate(100).size());
    }

    @Test
    void first15ItemsAreCorrect() {
        List<String> expected = List.of(
            "1", "2", "Fizz", "4", "Buzz",
            "Fizz", "7", "8", "Fizz", "Buzz",
            "11", "Fizz", "13", "14", "FizzBuzz");
        assertEquals(expected, fb.generate(100).subList(0, 15));
    }

    @Test
    void last7ItemsAreCorrect() {
        List<String> expected = List.of(
            "94", "Buzz", "Fizz", "97", "98", "Fizz", "Buzz");
        assertEquals(expected, fb.generate(100).subList(93, 100));
    }

    @Test
    void countOfEachWordIn1To100IsCorrect() {
        List<String> result = fb.generate(100);
        assertEquals(6,  Collections.frequency(result, "FizzBuzz")); // 15,30,...,90
        assertEquals(27, Collections.frequency(result, "Fizz"));     // หาร 3 ลงตัว 33 ตัว ลบ 6
        assertEquals(14, Collections.frequency(result, "Buzz"));     // หาร 5 ลงตัว 20 ตัว ลบ 6
    }
}