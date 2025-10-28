import java.util.Scanner;

public class Exercise9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the length of the room in metres: ");
        double length = input.nextDouble();

        System.out.print("Enter the width of the room in metres: ");
        double width = input.nextDouble();

        double area = length * width;

        double pricePerSquareMetre = 5.0;

        double totalCost = area * pricePerSquareMetre;


        System.out.printf("The size of carpet needed is: %.1f sq m\n", area);


        System.out.printf("The total cost of the carpet is: %.2f\n", totalCost);

    }
}
