import java.util.Scanner;

public class Exercise7 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int num;

        System.out.println( " Please enter a number: " );
        num = input.nextInt();
    
        while( num <= 0){
            System.out.println( " Number must be greater that 0 ");
            System.out.println( " PLease enter a number: " );
            num = input.nextInt();
        }
        
        for(int i = 0; i <= num; i++){
            System.out.println(i);
        }
        
        
        
    }
}