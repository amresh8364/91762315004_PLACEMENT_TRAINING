import java.util.HashSet;
import java.util.Scanner;

public class String6 {

    // Function to count jewels
    public static int numJewelsInStones(String jewels, String stones) {

        HashSet<Character> set = new HashSet<>();

        // Store jewels in set
        for (char c : jewels.toCharArray()) {
            set.add(c);
        }

        int count = 0;

        // Count matching stones
        for (char c : stones.toCharArray()) {
            if (set.contains(c)) {
                count++;
            }
        }

        return count;
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter jewels string: ");
        String jewels = sc.nextLine();

        System.out.print("Enter stones string: ");
        String stones = sc.nextLine();

        int result = numJewelsInStones(jewels, stones);

        System.out.println("Number of jewels in stones: " + result);

        sc.close();
    }
}
