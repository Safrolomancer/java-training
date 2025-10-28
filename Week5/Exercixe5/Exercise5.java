import java.util.Scanner;
public class Exercise5 {
       public static void main(String[] args)
       {
           Scanner sc = new Scanner(System.in);
           int number;
           System.out.println(" Enter a number between 1 and 10: " );
           number=sc.nextInt();
           while(!(number>=1 && number <=10))
           {
               System.out.println (" * Error * Number not in the range 1 to 10 ");
               System.out.println (" Enter a number between 1 and 10: " );
               number=sc.nextInt();
           }
        System.out.println("The number you enterd is: " + number);
    }
   }   