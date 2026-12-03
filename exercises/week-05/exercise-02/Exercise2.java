import java.util.Scanner;

public class Exercise2
{
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        
        
        System.out.println( " How nmany times would you like your name printed " );
        int times = input.nextInt();
        
        
        System.out.println( " Enter your name " );
        String name = input.next();
       
       
        
        for (int i = 1; i <= times; i= i + 1)
        {
            
            System.out.println(name);
        
        }
    }
}