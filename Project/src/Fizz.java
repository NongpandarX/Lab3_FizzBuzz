public class Fizz {
    public static boolean isFizz(int number) {
        return number % 3 == 0;
    }

    public static String convert(int number) {
        if (isFizz(number)) {
            return "Fizz";
        }
        return String.valueOf(number);
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }
}
