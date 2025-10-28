import java.util.Scanner;

public class Exercise4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an value for width of rectangle: ");
        double length = input.nextDouble();

        System.out.print("Enter an vale for length of rectangle: ");
        double width = input.nextDouble();

        double area = length * width;

        System.out.printf("The area of the rectangle is: %.2f\n", area);


    }
}
