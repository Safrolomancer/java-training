import java.util.Scanner;

public class Exercise1
{
    public static void main(String[] args)
    {
        //Scanner input = new Scanner(System.in);

        String sentence = "Java programming is both FUN and CHALLENGING!" , sentence2=sentence2 = "Java programming is both fun and challenging!";
        
        int length=sentence.length();
        
        System.out.println( "Length of the sentence:" + length );
        
        char charAt = sentence.charAt(9);
        System.out.println( "Character at index 10:" + charAt );
        
        
        //System.out.println( " Exracted word: " + sentence.substring(sentence.length() -10));
        System.out.println( "Exracted word: " + sentence.substring(24, 28));
        
        //=================What if I have small letter instead of big?==============
        
        //System.out.println("Contains CHALLENGING:" + sentence.contains("ChALLENGING"));
        System.out.println("Contains CHALLENGING:" + sentence.contains("CHALLENGING"));
        
        //==============================================
        System.out.print("Sentences are the same" );
        System.out.println(sentence.equals(sentence2));
        
        System.out.print("Sentences are exactly the same (case ignored):" );
        System.out.println(sentence.equalsIgnoreCase(sentence2));
        
        System.out.println("Uppercase sentence: " + sentence.toUpperCase());    
        System.out.println("Lowercase sentence: " + sentence.toLowerCase());  
        System.out.println("Trimmed sentence" + sentence.trim());  
        
    }
    
 
    
   
}