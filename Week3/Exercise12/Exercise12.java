import java.util.Scanner;

public class Exercise12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many 5 euro notes do you have ");
        int fiveNotes = input.nextInt();

        System.out.print("How many 10 euro notes do you have ");
        int tenNotes = input.nextInt();

        System.out.print("How many 20 euro notes do you have ");
        int twentyNotes = input.nextInt();

        int totalNotes = fiveNotes + tenNotes + twentyNotes;

        int totalAmount = (fiveNotes * 5) + (tenNotes * 10) + (twentyNotes * 20);

        System.out.println("Total number of notes: " + totalNotes);
        System.out.println("Total amount of money: €" + totalAmount);

    }
}
