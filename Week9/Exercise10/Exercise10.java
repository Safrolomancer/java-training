import java.util.Scanner;

public class Exercise10
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.println("Enter 5 integers:");

        // Вводим по одному числу с текстом как в примере
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number" + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Находим наименьшее и наибольшее значения
        int smallest = numbers[0];
        int largest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        // Вывод как на картинке
        System.out.println("The largest number is: " + largest);
        System.out.println("The smallest number is: " + smallest);
    }
}

