import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args) {

        int num1;
        int num2;

        Scanner input = new Scanner(System.in);

        System.out.print("PLease enter a whole number: ");
        num1 = input.nextInt();

        System.out.print("Please enter another whole number: ");
        num2 = input.nextInt();

        System.out.println(num1 + "added to " + num2 + " is " + (num1 + num2));
        System.out.println(num1 + " minus " + num2 + " is " + (num1 - num2));
        System.out.println(num1 + " multiplied by " + num2 + " is " + (num1 * num2));
        System.out.println(num1 + " divided " + num2 + " is " + (num1 / num2));
        System.out.println(
                "The remainder when you divide " + num1 + " by " + num2 + " is " + (num1 % num2));
    }
}
