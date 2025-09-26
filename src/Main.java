import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Count vowels  2.Reverse string  3.Check palindrome  4.Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 4) {
                System.out.println("Exiting program...");
                break;
            }

            System.out.print("Enter a string: ");
            String input = scanner.nextLine();

            if (choice == 1) System.out.println("Vowels: " + StringUtility.countVowels(input));
            else if (choice == 2) System.out.println("Reversed: " + StringUtility.reverseString(input));
            else if (choice == 3) System.out.println("Palindrome? " + StringUtility.isPalindrome(input));
            else System.out.println("Invalid choice!");
        }

        scanner.close();


    }
}