import java.util.Scanner;

public class Exercise6
{
    public static void main(String[] args)
    {
        int score = 75;
        Scanner input = new Scanner(System.in);
        
        System.out.print( " Enter your score " );
        score = input.nextInt();
        
        if (score >= 70)
        {
        System.out.println( " You passed " );
    } else{
        System.out.println( " You are failed ");
    }
        System.out.println( " The end " );
    }
}
