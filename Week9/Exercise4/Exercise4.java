import java.util.*; 
public class Exercise4
{ 
    public static void main(String args[]) 
    {   
        Scanner sc = new Scanner(System.in); 

        double t[] = new double[7];
        //One loop to fill the array with values
        //Loop Control variable i
        for(int i = 0; i < t.length ; i++)
        {
            System.out.println("Enter a value: ");
            t[i] = sc.nextDouble();
         }
        
        //A second loop to run after the array has been filled
        //This loop goes through the array and prints the contents of each element
        //Loop Control variable j
        for(int j = 0; j < t.length ; j++)
        {
            System.out.println("Value " + (j+1) + " is  : " + t[j] );
        }
    }
}
