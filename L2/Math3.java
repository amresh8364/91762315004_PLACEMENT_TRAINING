import java.util.Scanner;

public class Math3 {

    public static int numWaterBottles(int numBottles, int numExchange) {

        int totalDrank = numBottles;
        int empty = numBottles;

        while (empty >= numExchange) {

            int newBottles = empty / numExchange;

            totalDrank += newBottles;

            empty = (empty % numExchange) + newBottles;
        }

        return totalDrank;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bottles: ");
        int numBottles = sc.nextInt();

        System.out.print("Enter exchange rate: ");
        int numExchange = sc.nextInt();

        int result = numWaterBottles(numBottles, numExchange);

        System.out.println("Maximum bottles you can drink: " + result);

        sc.close();
    }
}
