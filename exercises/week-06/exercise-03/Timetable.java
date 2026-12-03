import java.util.Scanner;
public class Timetable
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int num;

        displayMenu();

        num= sc.nextInt();

        while(num !=4)
        {
            System.out.println();
            if(num == 1 )
            {
                System.out.println("9:15 class is Java IT101");
            }
            else if (num == 2)
            {
                System.out.println("10:15 class is Music IT202");
            }
            else if (num == 3)
            {
                System.out.println("11:15 class is Maths F01");
            } 
            else
            {
                System.out.println("Invalid Option ");
            }

            System.out.println();
            displayMenu();
            num= sc.nextInt();
        }
    }

    public static void displayMenu()
    {
        System.out.println("Timetable Enquiry System ");
        System.out.println("1. 9:15  ");
        System.out.println("2. 10:15 ");
        System.out.println("3. 11:15 ");
        System.out.println("4. Exit ");
        System.out.println("Please enter a query number: 1, 2, 3, or 4 to Exit");
    }
}
