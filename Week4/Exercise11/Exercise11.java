import java.util.Scanner;

public class Exercise11
{
    public static void main(String[] args)
    {
        int status;
        int salary;

        Scanner input = new Scanner(System.in);

        System.out.println("Please enter your Salesperson Status:");
        System.out.println("Enter 1 for Senior Salesperson Status");
        System.out.println("Enter 2 for Junior Salesperson Status");
        status = input.nextInt();

        if (status == 1) {
            salary = 400;
        } else {
            salary = 290;
        }

        System.out.println("Your Salary is " + salary + " Euro");
    }
}
