import java.util.Scanner;

public class Exam2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //int amount;
        System.out.println( "How many names will you enter: " );
        int amount = input.nextInt();
        for(int i = 1; i <= amount; i++){
            System.out.println( " Enter name " + i + ":");
            input.next();
        }
        //TODO Ask user how many names they want to enter 
        //TODO Input into integer variable size
        //String[] names = new String[amount];
        //String[] names = new String[10];
        String[] names = new String[10];
        
        //names[] = input.next();
        
        
        
        //TODO Create a String array names[] and use value entered by user to set size of array 
        //TODO Use a for loop to enter names from the user and fill the array  
        
          //System.out.println( "=========================== " + names );
        System.out.println( "=========================== " + names );
        
        
        //TODO Print all names in uppercase
        System.out.println("\nNames in uppercase:");
        for (int i = 0; i < i; i++) 
        {
            //TODO - print the content of the array to the screen in uppercase
            
            //System.out.println( "names names " + names.toUpperCase());
            System.out.println( "names names " );
        }

        //TODO Print names longer than 5 characters
        System.out.println("\nNames longer than 5 characters:");
        for (int i = 0; i < i; i++)
        {
            //TODO Print to the screen only the names stored in the array that are longer than 5 characters
            if(names.length >=5){
            
                System.out.println( names );
            
            }
            
          
        }
    }
}
