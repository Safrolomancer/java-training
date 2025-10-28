import java.util.Scanner;

public class Exercise10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter the year you were born: ");
        int birthYear = input.nextInt();


        int targetYear = 2050;


        int ageIn2050 = targetYear - birthYear;


        System.out.println("In " + targetYear + ", you will be " + ageIn2050 + " years old.");

        input.close();
    }
}
