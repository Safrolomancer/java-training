import java.util.Scanner;
public class Exercise6 {
    
    public static void main(String[] args) 
    
    {
        
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter your hourly rate: ");
        double hour = input.nextDouble();

        
        System.out.print("Enter the number of hours worked this week: ");
        double hWorked = input.nextDouble();

        
        double Pay = hour * hWorked;

        
        System.out.println("Your gross pay is: " + Pay);

        
        input.close();
    }
}
