import java.util.*; 
public class Exercise5
{ 
    public static void main(String args[]) 
    {   
        Scanner sc = new Scanner(System.in); 

        int myNumbers[] = new int[20];
        
        for(int i = 0; i < myNumbers.length ; i++)
        {
            System.out.println("Enter a number: ");
            myNumbers[i] = sc.nextInt();
            System.out.println("MyNumber[" + i + "] is  : " + myNumbers[i] );
         }
    }
}
