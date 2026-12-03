import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {

        int num1;
        int num2;
        int num3;

        Scanner input = new Scanner(System.in);

        System.out.print("PLease enter a whole number: ");
        num1 = input.nextInt();

        System.out.print("Please enter another whole number: ");
        num2 = input.nextInt();

        System.out.print("Please enter another whole number: ");
        num3 = input.nextInt();

        System.out.println(
                " Is "
                        + num1
                        + " less than (<) "
                        + num2
                        + " AAND is "
                        + num1
                        + " less "
                        + num3
                        + " "
                        + (num1 < num2 && num1 < num3));
        System.out.println(
                " Is "
                        + num1
                        + " less than (<) "
                        + num2
                        + " OR is "
                        + num1
                        + " less than "
                        + num3
                        + " "
                        + (num1 < num2 || num1 < num3));
    }
}
