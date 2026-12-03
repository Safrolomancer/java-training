import java.util.Scanner;

public class Exercise4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int choice;

        do
        {
            
            System.out.println("\n==== MENU ====");
            System.out.println("1. Say Hello");
            System.out.println("2. Calculate Square Root");
            System.out.println("3. Calculate Sum of Two Numbers");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.println("Hello!");
                    break;

                case 2:
                    System.out.print("Enter a number to find its square root: ");
                    double num = sc.nextDouble();
                    double sqr = Math.sqrt(num);  
                    System.out.println("Square Root = " + sqr);
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    double a = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double b = sc.nextDouble();
                    System.out.println("Sum = " + (a + b));
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please choose 1–4.");
            }

        } while(choice != 4);   


    }
}

