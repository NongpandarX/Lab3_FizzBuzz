import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BuzzTest {

    private static final List<Integer> MULTIPLES_OF_5 = List.of(
            5, 10, 15, 20, 25, 30, 35, 40, 45, 50,
            55, 60, 65, 70, 75, 80, 85, 90, 95, 100);

    @Test
    void testMultiplesOf5AreBuzz() {
        assertTrue(Buzz.isBuzz(5));
        assertTrue(Buzz.isBuzz(10));
        assertTrue(Buzz.isBuzz(20));
        assertTrue(Buzz.isBuzz(100));
    }

    @Test
    void testOtherNumbersAreNotBuzz() {
        assertFalse(Buzz.isBuzz(1));
        assertFalse(Buzz.isBuzz(3));
        assertFalse(Buzz.isBuzz(7));
        assertFalse(Buzz.isBuzz(98));
    }

    @Test
    void testEveryNumberFrom1To100() {
        for (int number = 1; number <= 100; number++) {
            boolean expected = MULTIPLES_OF_5.contains(number);
            assertEquals(expected, Buzz.isBuzz(number), "number = " + number);
        }
    }

    @Test
    void testBuzzCountFrom1To100() {
        int count = 0;
        for (int number = 1; number <= 100; number++) {
            if (Buzz.isBuzz(number)) {
                count++;
            }
        }
        assertEquals(20, count);
    }
}
