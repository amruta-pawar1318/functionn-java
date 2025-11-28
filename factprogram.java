import java.util.*;

public class factprogram {

    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
          System.out.print("Enter a number: ");
          int n = sc.nextInt();

          System.out.println("Factorial = " + factorial(n));
        }
    }
}