import java.util.Scanner;

public class FibonacciRec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        if (n >= 0)
            System.out.println("Fibonacci: " + fib(n));
        else
            System.out.println("Invalid Number");
    }

    public static int fib(int n) {
        if (n <= 1) return 1;
        return fib(n - 1) + fib(n - 2);
    }
}
