import java.util.*;

public class powercal{

    public static int power(int a, int b) {
        int result = 1;

        for (int i = 1; i <= b; i++) {
            result *= a;
        }
        return result;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter base number: ");
            int base = sc.nextInt();

            System.out.print("Enter exponent: ");
            int exp = sc.nextInt();

            System.out.println("Power = " + power(base, exp));
        }
    }
}