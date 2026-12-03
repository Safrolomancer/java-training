import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] cities = new String[5];
        int num;
        for (num = 1; num <= 5; num++) {
            System.out.println("Enter city name " + num + " :");
            cities[num - 1] = input.next();
        }
        System.out.println("\nCities in lowercase:");
        for (int i = 0; i < 5; i++) {
            System.out.println(cities[i].toLowerCase());
        }
        System.out.println("\nCities that contain the letter 'a':");
        for (int i = 0; i < cities.length; i++) {
            if (cities[i].contains("a")) {
                System.out.println(cities[i]);
            }
        }
    }
}
