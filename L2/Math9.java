import java.util.Scanner;

public class Math9 {

    public static int passThePillow(int n, int time) {

        int cycle = 2 * (n - 1);
        int t = time % cycle;

        if (t < n) {
            return 1 + t;
        } else {
            return n - (t - (n - 1));
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of people: ");
        int n = sc.nextInt();

        System.out.print("Enter time: ");
        int time = sc.nextInt();

        int result = passThePillow(n, time);

        System.out.println("Person holding pillow: " + result);

        sc.close();
    }
}
