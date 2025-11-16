import java.util.Scanner;

public class Exercise7
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int choice;

        do
        {
            System.out.println("\n===== TEMPERATURE CONVERTER =====");
            System.out.println("1. Convert Celsius to Fahrenheit");
            System.out.println("2. Convert Fahrenheit to Celsius");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter temperature in Celsius: ");
                    double celsius = sc.nextDouble();
                    double fahrenheit = (celsius * 9 / 5) + 32;
                    System.out.println("Fahrenheit = " + fahrenheit);
                    break;

                case 2:
                    System.out.print("Enter temperature in Fahrenheit: ");
                    double fTemp = sc.nextDouble();
                    double cTemp = (fTemp - 32) * 5 / 9;
                    System.out.println("Celsius = " + cTemp);
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1–3.");
            }

        } while(choice != 3);

    }
}
