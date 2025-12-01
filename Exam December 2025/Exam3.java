import javax.swing.JOptionPane;

public class Exam3
 {
    public static void main(String[] args) 
    {
        //String name, day, msg;
        //int age, times;
        
        String msg; 
        int times;
        
        //1. TODO - input name from the user as String using a JoptionPane showInputDialog() method and store in variable name
        
        String name = JOptionPane.showInputDialog(null, " Enter your name " );
        
        //2. TODO - input age from the user using JOptionPane method, convert to integer and store in variable age
        String age = JOptionPane.showInputDialog(null, " Enter your age " );
        int agenum = Integer.parseInt(age);
        
        //3. TODO Age-based greeting Task
            //TODO If the value stored in age is under 18 print - Hi [name], you're a young coder! using the JOptionPane.showMessageDialog() method
            //TODO Otherwise print print  - Welcome [name], ready to code!
            
        //if( agenum < 18){
        //JOptionPane.showMessageDialog(null, " Hi " + name + " you are a young coder! ");
        
        //}
        
        if( agenum > 18){
        
            JOptionPane.showMessageDialog(null, " Hi " + name + " ready to code ");
        
        }else{ 
            
            JOptionPane.showMessageDialog(null, " Hi " + name + " you are a young coder! ");; 
        
        }
      

        //4. TODO Day of the week message Task
            //TODO Ask the user to enter a day of the week from the user as String using JoptionPane showInputDialog() method and store in variable day
            //TODO Use a switch statement to print a message,using JOptionPane.showMessageDialog() method, depending on the entered value:
            //TODO          "Monday" → "Start of the week!"
            //TODO          "Friday" → "Almost weekend!"
            //TODO          "Saturday" or "Sunday" → "Enjoy your weekend!"
            //TODO          Any other day → "Just another day."
            
        String day = JOptionPane.showInputDialog(null, " Enter the day of the week " );
        
            int daynum = Integer.parseInt(day);
            
        //String[] numberdays= new numberdays[4]{Monday, Friday, Saturday, Sunday}; 
        
        //Monday = 1;
        //Friday = 2;
        //Saturday || Sunday = 3;
        
        //switch(day){
                
               // case 1: 
                    
                    
                   // break;
                //case 2:
                    
                    
                    
                   // break;
                    
                //case 3: 
                    
                  //  ;
                  
                    
                   // break;
                    
               // case 4:
                    
                    
                    
               // default: 
                    
            }

        


        //5.TODO Repeat message Task
            //TODO - input a message from the user using JOptionPane showInputDialog() method "Enter a message to repeat: " and store in variable msg
            //TODO - input a number from the user using JOptionPane method "Enter a message to repeat: ", convert to integer and store in variable times
            //TODO - call the method repeatMessage() from below and pass in copies of the values stored in msg and times;
        }

    // Method to repeat a message
//public void repeatMessage(String msg, int times){
       
        // TODO - Use a for loop to print the String msg TO THE SCREEN and repeat using the times value
    
  // }
//}









