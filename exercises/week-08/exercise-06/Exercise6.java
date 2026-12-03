import java.util.Scanner;

public class Exercise6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        int choice;

        do
        {
            System.out.println("\n=== CALCULATOR MENU ===");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.println("Result = " + (num1 + num2));
                    break;

                case 2:
                    System.out.println("Result = " + (num1 - num2));
                    break;

                case 3:
                    System.out.println("Result = " + (num1 * num2));
                    break;

                case 4:
                    if(num2 == 0)
                        System.out.println("Error: Cannot divide by zero!");
                    else
                        System.out.println("Result = " + (num1 / num2));
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option! Please enter 1–5.");
            }

        } while(choice != 5);


    }
}
