import java.util.Scanner;

public class Exercise8
{
    public static void main(String[] args)
    {
        int score = 75;
        Scanner input = new Scanner(System.in);
        
        System.out.print( " Enter your yearly salary " );
        score = input.nextInt();
        
        if (score >= 30000)
        {
        System.out.println( " YYou must pay 42% of TAX" );
    } else{
        System.out.println( " You must pay 26% Tax ");
    }}
}