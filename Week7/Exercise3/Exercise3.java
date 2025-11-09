import java.util.Scanner;

public class Exercise3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int num1;
        int num2;
        int num3;

        System.out.println("Please enter first number: ");
        num1 = sc.nextInt();

        System.out.println("Please enter second number: ");
        num2 = sc.nextInt();

        System.out.println("Please enter third number: ");
        num3 = sc.nextInt();


        int sum = add(num1, num2, num3);


        System.out.println(num1 + " plus " + num2 + " plus " + num3 + " is " + sum);
    }


    public static int add(int a, int b, int c)
    {
        int answer = a + b + c;
        return answer; 
    }
}
