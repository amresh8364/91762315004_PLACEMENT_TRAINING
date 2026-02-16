import java.util.Scanner;

public class String5 {

    // Function to defang IP address
    public static String defangIPaddr(String address) {
        return address.replace(".", "[.]");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter IP address: ");
        String input = sc.nextLine();

        String result = defangIPaddr(input);

        System.out.println("Defanged IP address: " + result);

        sc.close();
    }
}
