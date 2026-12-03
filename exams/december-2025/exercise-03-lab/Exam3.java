// Unfinished exercise. This lab draft extends the incomplete day-of-week attempt.

import javax.swing.JOptionPane;

public class Exam3 {
    public static void main(String[] args) {
        // String name, day, msg;
        // int age, times;

        // String name;
        // String day;

        String msg;
        int times;

        // 1. TODO: Read the name with JOptionPane.showInputDialog().
        String name = JOptionPane.showInputDialog(null, " Enter your name ");

        // 2. TODO: Read the age with JOptionPane and convert it to an integer.
        String age = JOptionPane.showInputDialog(null, " Enter your age ");
        int agenum = Integer.parseInt(age);

        // 3. TODO: Show the age-based greeting with JOptionPane.showMessageDialog().
        // Under 18: "Hi [name], you're a young coder!"
        // Otherwise: "Welcome [name], ready to code!"

        // if (agenum < 18) {
        //     JOptionPane.showMessageDialog(null, " Hi " + name + " you are a young coder! ");
        // }

        if (agenum > 18) {
            JOptionPane.showMessageDialog(null, " Hi " + name + " ready to code ");
        } else {
            JOptionPane.showMessageDialog(null, " Hi " + name + " you are a young coder! ");
        }

        // 4. TODO: Read the day of the week as a string with JOptionPane.showInputDialog().
        // Use a switch and JOptionPane.showMessageDialog() to display the matching message.
        // Monday → "Start of the week!"
        // Friday → "Almost weekend!"
        // Saturday or Sunday → "Enjoy your weekend!"
        // Any other day → "Just another day."
        String day = JOptionPane.showInputDialog(null, " Enter the day of the week ");

        // int daynum = Integer.parseInt(day);
        // int Monday = Integer.parseInt(Monday);

        // String[] numberdays= new numberdays[4]{ Monday, Friday, Saturday, Sunday};
        // String[] numberdays= new numberdays[ String Monday; Friday, Saturday, Sunday];

        // Monday = 1;
        // Friday = 2;
        // Saturday || Sunday = 3;

        // switch (day) {
        //     case 1:
        //         break;
        //     case 2:
        //         break;
        //     case 3:
        //         ;
        //         break;
        //     case 4:
        //     default:

        // 5. TODO: Read a message and a repeat count with JOptionPane.showInputDialog().
        // Convert the count to an integer and pass the message and count to repeatMessage().
    }

    // public void repeatMessage(String msg, int times) {
    //     TODO: Use a for loop to print the message to the console once per repetition.
    // }
}
