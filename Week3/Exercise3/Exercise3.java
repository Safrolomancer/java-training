import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.print("Enter an integer: ");
        int number = input.nextInt();


        int square = number * number;


        System.out.println( number + " squared is " + square);

    }
}
