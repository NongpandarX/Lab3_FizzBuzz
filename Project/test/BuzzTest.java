import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BuzzTest {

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
}
