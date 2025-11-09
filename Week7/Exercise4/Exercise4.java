import java.util.Scanner;

public class Exercise4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int num1;

        System.out.println("Please enter value for Y: ");
        num1 = sc.nextInt();
        
        int result1 = Method1(num1);
        int result2 = Method2(num1);
        int answer = result1 - result2;
        
        System.out.println( num1 + " squeared - ( " + num1 + " - 2 ) eaquels " + answer);
    }


    public static int Method1(int a )
    {
        int answer = a * a;
        return answer; 
    }
    
    public static int Method2(int b )
    {
        int answer2 = b - 2;
        return answer2; 
    }
}