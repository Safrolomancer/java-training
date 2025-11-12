import java.util.Scanner;
public class Exercise2
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in); 
        
        int loopNum = 0;
        char reply;
        String name, StudentNumber;
        int age;
        int totalAge = 0;
        
        do{
            
            System.out.println("Enter name");
            name = sc.next();
            
            System.out.println("Enter Student Number");
            StudentNumber = sc.next();
            
            System.out.println("Enter age");
            age = sc.nextInt();
            
            totalAge += age;
            loopNum = loopNum + 1;
            
            System.out.println("Enter another student record? ( y/n) ");
            
            reply = sc.next().charAt(0); // What does this line mean [ charAt(0) ]
           
          }while(reply == 'y' || reply == 'Y');
          
          System.out.println("Thx");
          System.out.println("Total number of students " + loopNum);
          //System.out.println("Avg age " + (double) totalAge / loopNum);
          System.out.println("Avg age " +  totalAge / loopNum);
 }
}