import java.util.Scanner;
public class Exercise2
{
    
    public static void main(String[] args)
    {   
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println( " How many lines do you want to printt " );
        num = sc.nextInt();
        
        for(int i = 1; i <= num ; i++)
        {
         drawStars();
         System.out.println();
        }
        
        
    }

    public static void drawStars()
    {
        int i;
        for(i =1; i <=50; i=i+1)
        {
            System.out.print("*");
        }
    }
}
