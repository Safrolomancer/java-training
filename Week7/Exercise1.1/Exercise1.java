import java.util.Scanner;

public class Exercise1
{
      public static void main(String [] args)
      {
         Scanner sc = new Scanner(System.in);
          int x;
          System.out.println("Please enter value to be squared: ");
          x = sc.nextInt();
          
          square(x); //Why here is "x" intead of "a" that we put in method square()?
          //square(88);
          //square(88+1);
    }
    
    public static void square( int a )
    {
      //int a;
      int answer = a * a;
      System.out.println( a + " squared is " + answer);
     
    }
    
}