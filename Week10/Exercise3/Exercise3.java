import java.util.Scanner;
import java.util.*;
import java.util.Arrays;

public class Exercise3
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        String[] names = new String[5];
        //Arrays.sort(names);

        System.out.println("Please Enter 5 Names:");

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = input.nextLine();
        }
        Arrays.sort(names);

        System.out.println("\nThe names in UpperCase:");
        for (String name : names) {
            System.out.println(name.toUpperCase());
        }
        //Arrays.sort(names);
    }
}