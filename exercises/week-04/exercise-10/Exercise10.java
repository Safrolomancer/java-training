import java.util.Scanner;

public class Exercise10 {
    public static void main(String[] args) {
        double mealCost;
        double discount;
        double finalCoast;

        Scanner input = new Scanner(System.in);
        System.out.println(" Enter your meal value ");
        mealCost = input.nextInt();

        if (mealCost >= 10) {
            discount = mealCost * 0.05;
            finalCoast = mealCost - discount;

            System.out.println(" Your new bill with discount is " + finalCoast);
        } else {
            System.out.println(" Sorry no discount ");
        }
    }
}
