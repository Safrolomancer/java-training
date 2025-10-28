import java.util.Scanner;

public class Exercise12
{
    public static void main(String[] args)
    {
        int x;
        int y;

        Scanner input = new Scanner(System.in);

        System.out.print("Please enter first integer value: ");
        x = input.nextInt();

        System.out.print("Please enter second integer value: ");
        y = input.nextInt();

        if (x > y) {
            System.out.println(x + " is the larger value");
        } else if (y > x) {
            System.out.println(y + " is the larger value");
        } else {
            System.out.println(x + " and " + y + " are equal ");
        }
    }
}