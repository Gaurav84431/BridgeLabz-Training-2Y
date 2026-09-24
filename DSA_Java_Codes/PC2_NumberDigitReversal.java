import java.util.Scanner;

public class PC2_NumberDigitReversal {
    public static long reverseNumber(long n) {
        boolean negative = n < 0;
        n = Math.abs(n);
        long reversed = 0;

        while (n > 0) {
            long digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }

        return negative ? -reversed : reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        System.out.println(reverseNumber(n));
    }
}
