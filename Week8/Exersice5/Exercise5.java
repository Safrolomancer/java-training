import java.util.Scanner;

public class Exercise5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int choice;

        double balance = 100;   
        int withdrawCount = 0;
        int depositCount = 0;
        int balanceCheckCount = 0;

        do
        {

            System.out.println("\nBank Online");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Balance");
            System.out.println("4. Account Details");
            System.out.println("5. Exit");
            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter amount to withdraw: ");
                    double wAmount = sc.nextDouble();

                    if(wAmount > balance)
                    {
                        System.out.println("Insufficient funds!");
                    }
                    else
                    {
                        balance -= wAmount;
                        withdrawCount++;
                        System.out.println("Withdrawal successful. New balance = " + balance);
                    }
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double dAmount = sc.nextDouble();

                    balance += dAmount;
                    depositCount++;
                    System.out.println("Deposit successful. New balance = " + balance);
                    break;

                case 3:
                    System.out.println("Your current balance is: " + balance);
                    balanceCheckCount++;
                    break;

                case 4:
                    System.out.println("\nACCOUNT DETAILS");
                    System.out.println("Times checked balance: " + balanceCheckCount);
                    System.out.println("Number of deposits: " + depositCount);
                    System.out.println("Number of withdrawals: " + withdrawCount);
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1–5.");
            }

        } while(choice != 5);


    }
}
