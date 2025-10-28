import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.print(" Enter the first decimal number: ");
        double num1 = input.nextDouble();


        System.out.print(" Enter the second decimal number: ");
        double num2 = input.nextDouble();

        double average = (num1 + num2) / 2;

      
        System.out.printf(" The average of the two numbers is " + average);


    }
}

