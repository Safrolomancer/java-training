import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {

        int num1;
        int num2;

        Scanner input = new Scanner(System.in);

        System.out.print("PLease enter a whole number: ");
        num1 = input.nextInt();

        System.out.print("Please enter another whole number: ");
        num2 = input.nextInt();

        System.out.println(" Is " + num1 + " less than (<) " + num2 + "   " + (num1 < num2));
        System.out.println(
                " Is " + num1 + " less than or equal (<=) " + num2 + "   " + (num1 <= num2));
        System.out.println(" Is " + num1 + " greater than (>) " + num2 + "   " + (num1 > num2));
        System.out.println(
                " Is " + num1 + " greater than or equal to (>=) " + num2 + "   " + (num1 >= num2));
        System.out.println(" Is " + num1 + " equal to (==) " + num2 + "   " + (num1 == num2));
        System.out.println(" Is " + num1 + " NOT equall to (!=) " + num2 + "   " + (num1 != num2));
    }
}
