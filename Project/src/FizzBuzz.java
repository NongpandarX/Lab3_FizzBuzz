public class FizzBuzz {
    public static String convert(int number) {
        // TODO (Nattapong_0389): Add FizzBuzz condition (divisible by 3 and 5)
        if (number % 3 == 0) {
            return "Fizz";
        }
        // TODO (Peeraphat_0533): Add Buzz condition (divisible by 5)
        return String.valueOf(number);
    }

    public static String[] generate1To100() {
        return new String[0];
    }

    public static void main(String[] args) {
        for (String value : generate1To100()) {
            System.out.println(value);
        }
    }
}
