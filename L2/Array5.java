import java.util.Scanner;

public class Array5 {

    public static int thirdMax(int[] nums) {

        Long first = null;
        Long second = null;
        Long third = null;

        for (int num : nums) {

            if ((first != null && num == first) ||
                (second != null && num == second) ||
                (third != null && num == third)) {
                continue; // skip duplicates
            }

            if (first == null || num > first) {
                third = second;
                second = first;
                first = (long) num;
            }

            else if (second == null || num > second) {
                third = second;
                second = (long) num;
            }

            else if (third == null || num > third) {
                third = (long) num;
            }
        }

        if (third == null) {
            return first.intValue();
        }

        return third.intValue();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = thirdMax(arr);

        System.out.println("Third Maximum Number: " + result);

        sc.close();
    }
}
