package app;
import java.util.Scanner;
public class OnlineBanking 
{
    // Array to store balances for 3 accounts
    static double[] balances = {1000, 2000, 3000};
    public static void main(String[] args) 
   	{
    	Scanner sc = new Scanner(System.in);
        while (true) 
       	{
      		System.out.println("\n===== Online Banking System =====");
       		System.out.println("1. Check Balance");
       		System.out.println("2. Deposit Money");
           	System.out.println("3. Withdraw Money");
           	System.out.println("4. Exit");
           	System.out.print("Choose an option: ");            
           	int choice = sc.nextInt();
          	switch (choice) 
           	{
              	case 1:
               		System.out.print("Enter account index (0-2): ");
               		int acc1 = sc.nextInt();
               		checkBalance(acc1);
               		break;
               	case 2:
               		System.out.print("Enter account index (0-2): ");
               		int acc2 = sc.nextInt();                		
               		System.out.print("Enter amount to deposit: ");
                	double dep = sc.nextDouble();
               		deposit(acc2, dep);
               		break;
               	case 3:
                	System.out.print("Enter account index (0-2): ");
                	int acc3 = sc.nextInt();
                	System.out.print("Enter amount to withdraw: ");
               		double wit = sc.nextDouble();
               		withdraw(acc3, wit);
               		break;
               	case 4:
               		System.out.println("Thank you for using Online Banking!");
               		sc.close();
               		System.exit(0);
               	default:
               		System.out.println("Invalid choice! Try again.");
           	}
       	}
   	}
    // Check balance
    public static void checkBalance(int index) 
    {
    	if (index >= 0 && index < balances.length) 
       	{
       		System.out.println("Balance for account " + index + ": $" + balances[index]);
        } 
       	else 
       	{
       		System.out.println("Invalid account index!");
       	}
    }
    // Deposit
    public static void deposit(int index, double amount)
    {
      	if (index >= 0 && index < balances.length) 
       	{
       		balances[index] += amount;
       		System.out.println("Deposit successful! New balance: $" + balances[index]);
        } 
       	else 
       	{
       		System.out.println("Invalid account index!");
       	}
    }
    // Withdraw
    public static void withdraw(int index, double amount) 
    {
       	if (index >= 0 && index < balances.length) 
       	{
       		if (amount <= balances[index]) 
       		{
       			balances[index] -= amount;
        		System.out.println("Withdrawal successful! New balance: $" + balances[index]);
        	} 
        	else 
       		{
       			System.out.println("Insufficient balance!");
       		}
       	} 
       	else 
       	{
       		System.out.println("Invalid account index!");
       	}
    }
}