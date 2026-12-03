import java.util.Scanner;

public class Exercise6 {
    public static void main(String[] args) {

        char choice;
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter a grade A B or C");
        choice =
                sc.next()
                        .charAt(
                                0); // Why should I put here 0, I took a look at the internet but
                                    // didnt get why

        switch (choice) {
            case 'A':
                System.out.println("Excellent");
                break;

            case 'B':
                System.out.println("Good");
                break;

            case 'C':
                System.out.println("Fair");
                break;

            default:
                System.out.println("Invalid grade! Please enter A B OR C");
                break;
        }
    }
}
