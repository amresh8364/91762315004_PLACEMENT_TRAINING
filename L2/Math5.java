import java.util.Scanner;

public class Math5 {

    // Function to find GCD
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Function to count common factors
    public static int commonFactors(int a, int b) {

        int gcdValue = gcd(a, b);
        int count = 0;

        for (int i = 1; i <= gcdValue; i++) {
            if (gcdValue % i == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int result = commonFactors(a, b);

        System.out.println("Number of common factors: " + result);

        sc.close();
    }
}
