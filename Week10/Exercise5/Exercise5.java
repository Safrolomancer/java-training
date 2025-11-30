import javax.swing.JOptionPane;

public class Exercise5 {
    public static void main(String[] args) {

        int age; // declare age OUTSIDE the loop

        do {
            String ageInput = JOptionPane.showInputDialog(null, "What is your age?");
            age = Integer.parseInt(ageInput); // update the variable

            JOptionPane.showMessageDialog(null, "You are " + age + " years old.");

        } while (age >= 0); // loop repeats until user enters a negative number
    }
}
