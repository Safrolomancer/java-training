import java.util.Scanner;

public class Exercise3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int choice;

        do
        {
            
            System.out.println("Enter a number (1–5): ");
            System.out.println("Enter 0 to Exit: ");
            choice = sc.nextInt();

            while (choice < 0 || choice > 5)   
            {
                System.out.println("Invalid input! Please enter 0–5 only.");
                choice = sc.nextInt();
            }

            
            switch(choice)
            {
                case 1:
                    System.out.println("Monday");
                    break;
                case 2:
                    System.out.println("Tuesday");
                    break;
                case 3:
                    System.out.println("Wednesday");
                    break;
                case 4:
                    System.out.println("Thursday");
                    break;
                case 5:
                    System.out.println("Friday");
                    break;
                case 0:
                    System.out.println("Goodbye");
                    break;
                
            }

        } while(choice != 0);

    }
}

