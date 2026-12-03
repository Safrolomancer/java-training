import java.util.Scanner;

public class Exercise11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Please input 1st number ");
        double num1 = input.nextDouble();

        System.out.print("Please input 2st number ");
        double num2 = input.nextDouble();

        System.out.print("Please input 3st number ");
        double num3 = input.nextDouble();

        System.out.print("Please input 4st number ");
        double num4 = input.nextDouble();

        double sum = num1 + num2 + num3 + num4;
        double average = sum / 4;

        System.out.printf("The average of the 4 numbers is: %.2f\n", average);

        input.close();
    }
}
