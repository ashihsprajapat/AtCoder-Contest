import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long x = sc.nextLong();
        long y = sc.nextLong();
        long z = sc.nextLong();

        long numerator = x - z * y;
        long denominator = z - 1;

        // t must be an integer and t >= 0
        if (numerator >= 0 && numerator % denominator == 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}