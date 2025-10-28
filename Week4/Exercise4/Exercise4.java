import java.util.Scanner;

public class Exercise4
{
    public static void main(String[] args)
    {

        int num;
        boolean inRange;


        Scanner input = new Scanner(System.in);


        System.out.print("Enter a number ");
        num = input.nextInt();
        
        inRange = (num>=1 && num<=100);

        System.out.println( " The number you entered is between 1 and 100: " + " " + (inRange));
        
    }
}