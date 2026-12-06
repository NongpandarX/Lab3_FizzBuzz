import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    public String convert(int n) {
        if (Fizz.isFizz(n) && Buzz.isBuzz(n)) return "FizzBuzz";
        if (Fizz.isFizz(n)) return "Fizz";
        if (Buzz.isBuzz(n)) return "Buzz";
        return String.valueOf(n);
    }

    public List<String> generate(int max) {
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= max; i++) {
            result.add(convert(i));
        }
        return result;
    }

    public static void main(String[] args) {
        FizzBuzz fb = new FizzBuzz();
        for (String s : fb.generate(100)) {
            System.out.println(s);
        }
    }
}
