import java.util.Scanner;

public class Math1 {

    public static int missingNumber(int[] nums) {

        int n = nums.length;

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (int num : nums) {
            actualSum += num;
        }

        return expectedSum - actualSum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements (range 0 to n):");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = missingNumber(arr);

        System.out.println("Missing number: " + result);

        sc.close();
    }
}
