import java.util.Scanner;
public class Exercise9
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        double[] decNums = new double[5];
        double sum = 0;
        double avg;

        System.out.println("Enter a value");

        
        for (int i = 0; i < decNums.length; i++) {
            decNums[i] = input.nextDouble();
            System.out.println("Enter a value");
            sum += decNums[i];
        }

        //avg = (double) sum / decNums.length;
        avg =  sum / decNums.length;
        
        System.out.println("The sum of all  numbers is: " + sum);
        System.out.println("Avg is: " + avg);
    }
}