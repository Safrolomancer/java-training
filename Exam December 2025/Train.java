import java.util.Scanner;

public class Train {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println( "How many names will you enter: " );
        
        int amount = input.nextInt();
        for(int d = 1; d <= amount; d++){
            System.out.println( " Enter name " + d + ":");
            input.next();
        
        }
        
        String[] names = new String[amount];
        
        System.out.println("\nNames in uppercase:");
        
        
        System.out.println( amount.toUpperCase());
     

        
        System.out.println("\nNames in uppercase:");
        for (int i = 0; i < amount; i++) 
        {
            //TODO - print the content of the array to the screen in uppercase
            
            //System.out.println( "names names " + names.toUpperCase());
            //System.out.println( toUpperCase(amount));
            //System.out.println( i.toUpperCase());
            //System.out.println( toUpperCase(i));
            System.out.println( amount.toUpperCase());
        }

        //TODO Print names longer than 5 characters
        System.out.println("\nNames longer than 5 characters:");
        for (int i = 0; i < i; i++)
        {
            //TODO Print to the screen only the names stored in the array that are longer than 5 characters
            
          
        }
    }
}
