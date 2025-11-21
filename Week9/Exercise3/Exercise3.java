import java.util.Scanner; 
public class Exercise3
{
    public static void main(String args[]) 
    { 
        Scanner sc = new Scanner(System.in); 
        int[] someArray; 
        int size; 
        System.out.print("How many elements to store in the array: "); 
        size = sc.nextInt(); 
        someArray = new int[size];
        System.out.println(); 
        System.out.println("There are " + someArray.length + " elements in the array2"); 
        System.out.println("The length of the array is: " + someArray.length);
    } 
}
