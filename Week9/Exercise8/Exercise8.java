import java.util.Scanner;

public class Exercise8
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        double[] decNums = new double[10];
        double sum = 0;

        System.out.println("Enter a value");

        
        for (int i = 0; i < decNums.length; i++) {
            decNums[i] = input.nextDouble();
            sum += decNums[i];
        }

        System.out.println("The sum of all 10 numbers is: " + sum);
    }
}

         