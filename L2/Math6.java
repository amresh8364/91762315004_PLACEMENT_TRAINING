import java.util.Scanner;

public class Math6 {

    public static int[] constructRectangle(int area) {

        int w = (int) Math.sqrt(area);

        while (area % w != 0) {
            w--;
        }

        int l = area / w;

        return new int[]{l, w};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter area: ");
        int area = sc.nextInt();

        int[] result = constructRectangle(area);

        System.out.println("Length: " + result[0]);
        System.out.println("Width: " + result[1]);

        sc.close();
    }
}
