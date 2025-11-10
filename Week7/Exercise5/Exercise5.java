import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args){
    
        int choice;
        Scanner sc = new Scanner(System.in);
        
        System.out.println( " Enter number from 1 to 5 " );
        choice = sc.nextInt();
        
        switch(choice){
        
        case 1:
            System.out.println("Monday");
                break;
        
        case 2:
            System.out.println("Tuesday");
                break;
            
        case 3:
            System.out.println("Wednesday");
                break;
            
        case 4: 
            System.out.println("Thu");
                break;
            
        case 5:  
            System.out.println("Fri");
                break;
                
                default:
                System.out.println("Invalid");
                break;
        
        }    
    }
}
