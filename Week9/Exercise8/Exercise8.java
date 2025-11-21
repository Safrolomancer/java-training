import java.util.Scanner; 
public class Exercise8
{ 
    public static void main(String args[]) 
    {   
        Scanner sc = new Scanner(System.in);
        
        

int[] a = {10,20,30,40,50};
int sum = IntStream.of(a).sum();
System.out.println("The sum is " + sum);

       
            }
        }
            //System.out.println( " There are " + sum + " even numbers added" );