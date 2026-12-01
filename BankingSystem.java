import java.util.Scanner;

public class BankingSystem
{
    static class Account
    {
        private final String name;
        private double balance;

        Account(String name, double startingBalance)
        {
            if (name == null || name.trim().isEmpty())
            {
                throw new IllegalArgumentException("Name cannot be empty.");
            }
            if (Double.isNaN(startingBalance) || Double.isInfinite(startingBalance) || startingBalance < 0)
            {
                throw new IllegalArgumentException("Starting balance cannot be negative");
            }
            this.name = name.trim();
            this.balance = startingBalance;
        }

        public String getName()
        {
            return name;
        }
        
        public double getBalance()
        {
            return balance;
        }

        public void deposit(double amount)
        {
            validateAmount(amount);
            balance += amount;
        }

        public void withdraw(double amount)
        {
            validateAmount(amount);
            if (amount > balance)
            {
                throw new IllegalArgumentException("Insufficient balance.");
            }
            balance -= amount;
        }

        private void validateAmount(double amount)
        {
            if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0)
            {
                throw new IllegalArgumentException("Amount must be a positive number.");
            }
        }
    }

    private static final int DISPLAY = 1;
    private static final int DEPOSIT = 2;
    private static final int WITHDRAW = 3;
    private static final int EXIT = 4;

    private static String formatMoney(double amount)
    {
        return String.format("%.2f", amount);
    }

    private static void printMenu()
    {
        System.out.println("\n==== BANKING SYSTEM ====");
        System.out.println("1. Display Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("Enter choice: ");
    }

    private static int readChoice(Scanner scanner)
    {
        try
        {
            return Integer.parseInt(scanner.nextLine().trim());
        }
        catch (NumberFormatException e)
        {
            return -1;
        }
    }

    private static double readAmount(Scanner scanner)
    {
        System.out.println("Enter amount: ");
        return Double.parseDouble(scanner.nextLine().trim());
    }

    public static void main(String[] args)
    {
        Account account = new Account("John", 1000);

        try (Scanner scanner = new Scanner(System.in))
        {
            int choice;

            do
            {
                printMenu();
                choice = readChoice(scanner);

                try
                {
                    switch (choice)
                    {
                        case DISPLAY:
                            System.out.println("Account Name: " + account.getName());
                            System.out.println("Balance: " + formatMoney(account.getBalance()));
                            break;
                        case DEPOSIT:
                            account.deposit(readAmount(scanner));
                            System.out.println("Deposit successful! New balance: " + formatMoney(account.getBalance()));
                            break;
                        case WITHDRAW:
                            account.withdraw(readAmount(scanner));
                            System.out.println("Withdraw successful! New balance: " + formatMoney(account.getBalance()));
                            break;
                        case EXIT:
                            System.out.println("Thank you for banking!");
                            break;
                        default:
                            System.out.println("Invalid choice.");
                    }
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Please enter a valud number.");
                }
                catch (IllegalArgumentException e)
                {
                    System.out.println(e.getMessage());
                }
            }
            while (choice != EXIT);
        }
    }
}