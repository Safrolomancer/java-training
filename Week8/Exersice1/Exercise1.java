import java.util.Scanner;

public class Exercise1 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in); 
        
        char reply;
        String name, StudentNumber;
        int courseYear;
        
        do{
            
            System.out.println("Enter name");
            name = sc.next();
            
            System.out.println("Enter Student Number");
            StudentNumber = sc.next();
            
            System.out.println("Enter Course Year");
            courseYear = sc.nextInt();
            
            System.out.println("Enter another student record? ( y/n) ");
            
            reply = sc.next().charAt(0); // What does this line mean [ charAt(0) ]
           
          }while(reply == 'y' || reply == 'Y');
 }
}


