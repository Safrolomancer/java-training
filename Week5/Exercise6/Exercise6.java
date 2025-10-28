import java.util.Scanner;

public class Exercise6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num;        
        int total = 0;  

        for (int i = 1; i <= 5; i++) {
            System.out.print( " PLease enter a number: " );
            num = input.nextInt();
            total = total + num;   
        }

        int avg = total / 5; 

        System.out.println("The total of the numbers is: " + total);
        System.out.println("The average of the numbers is: " + avg);
    }
}
 