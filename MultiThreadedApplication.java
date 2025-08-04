
//////////////////////////////////////////////////
import java.util.Scanner;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
//////////////////////////////////////////////////

// bank account class
class BankAccount
{
    private long lBalance = 1000; // Shared balance
    private final Lock lockObj = new ReentrantLock(); // Lock object

    public synchronized void withdraw(long lAmount, String sThreadName) 
    {
        if(lBalance >= lAmount) 
        {
            System.out.println(sThreadName + " is withdrawing $" + lAmount);
            lBalance -= lAmount;
            System.out.println(sThreadName + " completed withdrawal. Balance: $" + lBalance);
        } 
        else 
        {
            System.out.println(sThreadName + " tried to withdraw $" + lAmount + " but insufficient funds.");
        }
    }

    public synchronized void deposit(long lAmount, String sThreadName) 
    {
        System.out.println(sThreadName + " is depositing $" + lAmount);
        lBalance += lAmount;
        System.out.println(sThreadName + " completed deposit. Balance: $" + lBalance);
    }

    public synchronized long getBalance() 
    {
        return lBalance;
    }
}

// Deposit class as Thread
class DepositThread implements Runnable 
{
    private final BankAccount account;
    private final long lAmount;
    private final String sThreadName;

    public DepositThread(BankAccount account, long lAmount, String sThreadName) 
    {
        this.account = account;
        this.lAmount = lAmount;
        this.sThreadName = sThreadName;
    }

    @Override
    public void run() 
    {
        account.deposit(lAmount, sThreadName);
    }
}

// Withdraw class as Thread
class WithdrawThread implements Runnable 
{
    private final BankAccount account;
    private final long lAmount;
    private final String sThreadName;

    public WithdrawThread(BankAccount account, long lAmount, String sThreadName) 
    {
        this.account = account;
        this.lAmount = lAmount;
        this.sThreadName = sThreadName;
    }

    @Override
    public void run() 
    {
        account.withdraw(lAmount, sThreadName);
    }
}

public class MultiThreadedApplication 
{
    public static void main(String[] args) 
    {
        //////////////////////////////////////////////////
        BankAccount account = new BankAccount();
        Scanner scannerObj = new Scanner(System.in);
        int iChoice;
        long lAmount;
        int iThreadCounter = 1;
        Thread userThread;
        //////////////////////////////////////////////////

        while (true) 
        {
            System.out.println("\n===== Bank Menu =====");
            System.out.println("0. Exit");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("=======================");
            System.out.print("Enter your choice: ");
            iChoice = scannerObj.nextInt();
            System.out.println("=======================");

            switch (iChoice) 
            {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    lAmount = scannerObj.nextLong();
                    userThread = new Thread(new DepositThread(account, lAmount, "Deposit" + iThreadCounter++));
                    userThread.start();
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    lAmount = scannerObj.nextLong();
                    userThread = new Thread(new WithdrawThread(account, lAmount, "Withdraw" + iThreadCounter++));
                    userThread.start();
                    break;

                case 3:
                    System.out.println("Current Balance: $" + account.getBalance());
                    break;

                case 0:
                    System.out.println("Thank you for using...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            try 
            {
                Thread.sleep(300); // Simulate delay
            } 
            catch (InterruptedException e1) 
            {
                System.out.println("ERROR: "+e1.getMessage());
            }
        }
    }
}
