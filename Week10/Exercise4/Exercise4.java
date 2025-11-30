import java.util.Scanner;
import java.util.*;
import java.util.Arrays;
import javax.swing.JOptionPane;

public class Exercise4
{
    public static void main(String[] args){
        JOptionPane.showMessageDialog( null, "YOU ENTERED AN INVALID NUMBER!!" , "ERROR", JOptionPane.WARNING_MESSAGE );
        
        nammee();
        } 
        
    public static void nammee (){  
         String name;
         name= JOptionPane.showInputDialog(null, "What is your name");
         System.out.println("The Name you entered is: \n" + name.toUpperCase());
         System.out.println("Your name in Capital Letters is:\n" + name.toUpperCase());
         System.out.println("There are:\n" + name.length() + "\ncharacters in your name.");        
        }
    }