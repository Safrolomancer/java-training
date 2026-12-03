import java.util.Scanner;

public class Exam1 {
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        int choice;
        
        do{
            
            System.out.println(" ============== Menu ====== ");
            System.out.println("1.Calculate Cube ");
            System.out.println("2.Convert to lowercase");
            System.out.println("3.Countdown");
            System.out.println("4.Exit");
            System.out.println("Enter your choice");
            choice = input.nextInt();
            
            switch(choice){
                
                case 1: 
                    int dig1;
                    System.out.println( " Enter your choice " );
                    dig1=input.nextInt();
                    
                    System.out.println( " Enter a number " );
                    int num = input.nextInt();
                    
                    cube(dig1 , num);
                    
                    break;
                case 2:
                    
                    System.out.println( " Enter a word " );
                    String word = input.next();
                    
                    System.out.println( " In lower case " + word.toLowerCase());
                    
                    break;
                    
                case 3: 
                    
                    System.out.println( " Enter a number to countdown from: " );
                    int down = input.nextInt();
                    
                    countdown(down);
                    
                    
                    break;
                    
                case 4:
                    
                    System.out.println( " Exiting " );
                    
                default: 
                    System.out.println( " Invalid choice! ");
            }
        }while(choice != 4);
    }
    
    public static void cube(int dig1, int num){
    
        int answer = dig1 * num;
        System.out.println( " Value cube: " + answer );
    
    }
    
    public static void countdown(int down){
    int i = 0;
    for( i = down; i >= 0; i--){
        
        System.out.println(" ---------------------- " + down + " ---------------- ");
        down = down - 1;
        //i--;
        
    }
    }
}
