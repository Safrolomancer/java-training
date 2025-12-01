import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.Period;

public class Exercise3{
    public static void main(String[] args) {

        String name;
        name = JOptionPane.showInputDialog(null, " Enter your name ");

        if( name.length() < 10 ){
         JOptionPane.showMessageDialog(null, "Your name length is fewer than 10");
        }
        
        int birthYear = 0;
        try{
         String year;
         year = JOptionPane.showInputDialog(null, " Date of birthday ");
         birthYear = Integer.parseInt(year);
         JOptionPane.showMessageDialog(null, " Year " + birthYear);
        
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, " Enter a number please ");
        }
        calculateAge(birthYear);
        
        String subject;
        subject = JOptionPane.showInputDialog(null, " Favourite subject ", "Maths" );
        
        switch( subject ) {
        
            case 1 : 
                String m = Maths;
                maths = Integer.parseInt(m);
                
                if( subject == m)
                
                
        
        
            break; 
            
            default: 
                
        }
        
        // Favourite school subject
        //TODO: Ask the user for their favourite subject using showInputDialog()
        //TODO: Create a switch statement to compare the users favourite subject and
        //Display a message (using JOptionPane showMessageDialog() method) depending on the value entered:
        // “Maths” → “Maths is a great logical subject!”
        // “Science” → “Science helps us understand the world!”
        // “History” → “History teaches us about the past!”
        // Any other subject → “Nice choice!”

        JOptionPane.showMessageDialog(null, "Program finished!");
    }

    // Method to calculate age
    public static void calculateAge(int birthYear) {
        //TODO: Use the current year 2025 to calculate the user's age
        //TODO: Display the age using JOptionPane.showMessageDialog()
        int currentYear = LocalDate.now().getYear();
        int age;
        age = currentYear - birthYear;
        JOptionPane.showMessageDialog(null, " Your age is : " + age );
    }
}
