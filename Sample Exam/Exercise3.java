import javax.swing.JOptionPane;

public class Exercise3{
    public static void main(String[] args) {
        //TODO: Ask the user to enter their name using showInputDialog() and        
        //store in a variable
        String name;
        name = JOptionPane.showInputDialog(null, " Enter your name ");
        
        
        

        //Check name length:
        //TODO: Use an if statement to check if the name has fewer than 10 characters
        //TODO: Display the correct message depending on the name length
        if( name.length() < 10 ){
         JOptionPane.showMessageDialog(null, "Your name length is fewer than 10");
        }
        
        //Year of birth
        //TODO: Ask the user to enter their year of birth using showInputDialog()
        //TODO: Convert to an integer and store in a variable
        //TODO: Call calculateAge() and pass the converted integer value
        
        int yearnum = 0;
        try{
         String year;
         year = JOptionPane.showInputDialog(null, " Date of birthday ");
         yearnum = Integer.parseInt(year);
         JOptionPane.showMessageDialog(null, " Year " + year);
        
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, " Enter a number please ");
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

    }
}
