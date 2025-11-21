import java.util.Scanner; 
public class Exercise7
{ 
    public static void main(String args[]) 
    {   
        Scanner sc = new Scanner(System.in);
        
        
        int myNumbers[] = new int[5];
        int sum = 0 ;

        
        for(int i = 0; i < myNumbers.length ; i++)
        {
            System.out.println("Enter a number: ");
            myNumbers[i] = sc.nextInt();
            System.out.println( " ========== " );

            if (myNumbers[i] % 2 == 0 ){
                System.out.println( myNumbers[i] + " is an even number " );
                
                sum++;
                
                //int[] sum = add { myNumbers[i] };
                
                
            }
        }
            System.out.println( " There are " + sum + " even numbers added" );
        
    }
}