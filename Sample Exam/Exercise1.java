import java.util.Scanner;

public class Exercise1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int choice;

        // TODO: Create a menu loop using a do-while statement
        do {
            // TODO: Print the menu options
            System.out.println("=== MENU ===");
            System.out.println(" 1. Half a number");
            System.out.println(" 2. Length of a word");
            System.out.println(" 3. Exit");

            // TODO: Ask the user to enter their choice
            System.out.print("Enter your choice: ");

            // TODO: Accept the choice from the user
            choice = input.nextInt();

            // TODO: Use a switch statement to handle menu choices
            switch (choice) {

                case 1:
                    // TODO: Prompt the user to enter an integer
                    System.out.print("Enter a number: ");

                    // TODO: Accept integer and store in a variable
                    int num = input.nextInt();

                    // TODO: Call halfNum() and pass in a copy of the integer value
                    int result = halfNum(num);

                    // TODO: Display the result returned
                    System.out.println("Half of " + num + " is: " + result);
                    break;

                case 2:
                    // TODO: Ask the user for a word
                    System.out.print("Enter a word: ");

                    // Clear leftover newline
                    input.nextLine();

                    // TODO: Accept the word and store in a variable
                    String word = input.nextLine();

                    // TODO: Print the length of the word entered
                    System.out.println("Length of the word: " + word.length());
                    break;

                case 3:
                    // TODO: Display a goodbye message
                    System.out.println("Exiting program… Goodbye!");
                    break;

                default:
                    // TODO: Handle invalid menu choices
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);
    }

    // Method to half a number
    public static int halfNum(int n) {
        // TODO: Return half of n
        return n / 2;
    }
}

