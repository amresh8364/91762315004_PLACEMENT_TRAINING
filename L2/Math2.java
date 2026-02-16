import java.util.Scanner;

public class Math2 {

    public static int maximum69Number(int num) {

        char[] digits = String.valueOf(num).toCharArray();

        for (int i = 0; i < digits.length; i++) {

            if (digits[i] == '6') {
                digits[i] = '9';
                break; // only one change allowed
            }
        }

        return Integer.parseInt(new String(digits));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number (only 6 and 9): ");
        int num = sc.nextInt();

        int result = maximum69Number(num);

        System.out.println("Maximum 69 Number: " + result);

        sc.close();
    }
}
