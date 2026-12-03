import java.util.Scanner;

public class Exercise2
{
      public static void main(String [] args)
      {
         Scanner sc = new Scanner(System.in);
          int num1;
          int num2;
          int num3;
          System.out.println("Please enter first number: ");
          num1 = sc.nextInt();
          System.out.println("Please enter second number: ");
          num2 = sc.nextInt();
          System.out.println("Please enter third number: ");
          num3 = sc.nextInt();
          
         // add(); //add(num1 , num2 , num3);
          //System.out.print();
          
          add(num1, num2, num3);
        }
    
    public static void add(int a, int b, int c) //public static void add( int num11, int num21, int num31)
    {
         
      int answer = a + b + c ;
      System.out.println( a + " plus " + b + " plus " + c + " is " + answer);
     
    }
    
    public static void drawStars(int num)
    {
        for(int i = 1; i <= num ; i++)
        {
            System.out.print("*");
        }
    }
    
}



   


