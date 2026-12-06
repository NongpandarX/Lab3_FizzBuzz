public class FizzBuzz {
    public static String convert(int number) {
        if (number % 3 == 0) {
            return "Fizz";
        }
        if (Buzz.isBuzz(number)) {
            return "Buzz";
        }
        return String.valueOf(number);
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }
}
