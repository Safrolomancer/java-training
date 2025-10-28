import java.util.Scanner;

public class Exercise8 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int num;

        System.out.println( " Please enter your age: " );
        num = input.nextInt();
    
        while( num <= 0){
            System.out.println( " Invalid age. PLease re-enter your age: ");
            num = input.nextInt();
        }
          
        int newage = num + 1;
        System.out.println( " Next year you will be: " + newage);
        
        
        
    }
}