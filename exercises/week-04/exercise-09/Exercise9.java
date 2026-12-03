import java.util.Scanner;

public class Exercise9 {
    public static void main(String[] args) {
        int totalCopies;
        int totalCost;

        System.out.println(" Photocopying Charges ");
        System.out.println(" --------------------- ");
        System.out.println(" 5 cent each for the first 100 copies ");
        System.out.println(" 3 cent each for any additional copies ");

        Scanner input = new Scanner(System.in);
        System.out.println(" How many photocop1ies do you want to make ");
        totalCopies = input.nextInt();

        if (totalCopies <= 100) {
            totalCost = totalCopies * 5;
        } else {
            int firstPart = 100 * 5;
            int extraPart = (totalCopies - 100) * 3;
            totalCost = firstPart + extraPart;
        }

        double totalCostEuro = totalCost / 100.0;
        System.out.println(" Total cost: " + totalCostEuro);
    }
}
