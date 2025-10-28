import java.util.Scanner;

public class Exercise5
{
    public static void main(String[] args)
    {
        int age = 20;
        Scanner input = new Scanner(System.in);
        
        System.out.print( " Enter your age " );
        age = input.nextInt();
        if (age >= 18)
        {
        System.out.println( " You are eligeble to vote. " );
        }
        System.out.println( " The End ");
    }
}