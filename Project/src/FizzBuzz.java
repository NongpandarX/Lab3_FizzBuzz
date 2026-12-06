public class FizzBuzz {
    public static String convert(int number) {
        if (Fizz.isFizz(number)) {
            return "Fizz";
        }
        if (Buzz.isBuzz(number)) {
            return "Buzz";
        }
        return String.valueOf(number);
    }

    public static String[] generate1To100() {
        String[] result = new String[100];
        for (int i = 1; i <= 100; i++) {
            result[i - 1] = convert(i);
        }
        return result;
    }

    public static void main(String[] args) {
        for (String value : generate1To100()) {
            System.out.println(value);
        }
    }
}
