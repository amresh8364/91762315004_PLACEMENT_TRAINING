import java.util.Scanner;

public class String4 {

    // Function to calculate score
    public static int scoreOfString(String s) {

        int score = 0;

        for (int i = 1; i < s.length(); i++) {
            score += Math.abs(s.charAt(i) - s.charAt(i - 1));
        }

        return score;
    }

    // Main method for VS Code
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        int result = scoreOfString(input);

        System.out.println("Score of the string: " + result);

        sc.close();
    }
}
