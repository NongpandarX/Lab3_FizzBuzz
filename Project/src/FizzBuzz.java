import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    public String convert(int n) {
        if (n % 3 == 0 && n % 5 == 0) return "FizzBuzz";  // ต้องเช็กก่อน Fizz/Buzz
        if (n % 3 == 0) return "Fizz";
        if (n % 5 == 0) return "Buzz";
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