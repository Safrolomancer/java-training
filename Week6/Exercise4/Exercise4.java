import java.util.Scanner;

public class Exercise4
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Programming Fundamentals 1 Module");
            System.out.println("---------------------------------");
            System.out.println("Enter 1 to see module details");
            System.out.println("Enter 2 to Exit");
            System.out.print("Your choice: ");
            
            choice = input.nextInt();
            System.out.println();

            if (choice == 1) {
                displayModuleDetails();
            } 
            else if (choice == 2) {
                System.out.println("Goodbye");
            } 
            else {
                System.out.println("The number you entered is invalid - please choose 1 of the correct options:");
                System.out.println();
            }

        } while (choice != 2);

        input.close();
    }

    public static void displayModuleDetails()
    {
        System.out.println("---------------------------------");
        System.out.println("SETU");
        System.out.println("B.Sc in Software Systems Development");
        System.out.println("Year 1");
        System.out.println("Semester 1");
        System.out.println("Programming Fundamentals 1");
        System.out.println("Sept - Dec 2024");
        System.out.println("---------------------------------");
        System.out.println();
    }
}

