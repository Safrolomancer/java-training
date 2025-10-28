import java.util.Scanner;

public class Exercise7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter length of 3d rectangle ");
        double length = input.nextDouble();

       
        System.out.print("Enter width of 3D rectangle ");
        double width = input.nextDouble();

        
        System.out.print("Enter height of 3D rectangle  ");
        double height = input.nextDouble();

        
        double volume = length * width * height;

      
        System.out.printf("The Volume of the rectangle is: %.1f\n", volume);

    }
}
