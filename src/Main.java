import java.util.Scanner;
import model.*;
import service.BankService;

public class Main {
    private static final BankService bankService = new BankService(); 
    private static final Scanner scanner = new Scanner(System.in);    
    
    public static void main(String[] args) {
        while (true) {
            System.out.println("\nBanking System Menu");
            System.out.println("1. Create Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. View Account");
            System.out.println("6. View Transactions");
            System.out.println("7. Exit");
            System.out.print("Select option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1 -> createCustomer();
                case 2 -> createAccount();
                case 3 -> performDeposit();
                case 4 -> performWithdraw(); 
                case 5 -> viewAccount();
                case 6 -> viewTransactions();
                case 7 -> {
                    System.out.println("Exiting system...");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }
    
    private static void createCustomer() {
        System.out.print("Enter customer ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();

        bankService.createCustomer(id, password, name, address, phone);
        System.out.println("Customer created successfully!");
    }
    
    private static void createAccount() {
        System.out.print("Enter customer ID: ");
        String customerId = scanner.nextLine();
         System.out.print("Enter password of customer: ");
        String passwordCustomer = scanner.nextLine();
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter password for account: ");
        String passwordAccount = scanner.nextLine();
        System.out.println("Select account type:");
        System.out.println("1. Savings");
        System.out.println("2. Current");
        System.out.println("3. Fixed Deposit");
        System.out.print("Enter choice: ");
        int typeChoice = scanner.nextInt();
        scanner.nextLine();
        
        AccountType type = switch (typeChoice) {
            case 1 -> AccountType.SAVINGS;
            case 2 -> AccountType.CURRENT;
            case 3 -> AccountType.FIXED_DEPOSIT;
            default -> throw new IllegalArgumentException("Invalid account type choice");
        };
        
        bankService.createAccount(customerId, passwordCustomer, accountNumber, passwordAccount, type);
        System.out.println("Account created successfully!");
    }
    
    private static void performDeposit() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.println("Enter password for account: ");
        String passwordAccount = scanner.nextLine();
        if (bankService.getAccount(accountNumber, passwordAccount) == null) {
            System.out.println("Invalid account number or password.");
            return;
        }
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        
        bankService.deposit(accountNumber, amount, description);
        System.out.println("Deposit successful!");
    }
    
    private static void performWithdraw() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
         System.out.println("Enter password: ");
        String password = scanner.nextLine();
        if (bankService.getAccount(accountNumber, password) == null) {
            System.out.println("Invalid account number or password.");
            return;
        }
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        bankService.withdraw(accountNumber, amount, description);
        System.out.println("Withdrawal successful!");
    }

    private static void viewAccount() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        Account account = bankService.getAccount(accountNumber, password);
        if (account != null) {
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Account Type: " + account.getType());
            
            System.out.println("Balance: " + account.getBalance());
            System.out.println("Transactions:");
            for (Transaction tx : account.getTransactions()) {
                System.out.println(" - " + tx.getType() + ": " + tx.getAmount() + " (" + tx.getDescription() + ")");
            }
        } else {
            System.out.println("Account not found.");
        }
    }
    public static void  viewTransactions() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter password for account: ");
        String passwordAccount = scanner.nextLine();
        Account account = bankService.getAccount(accountNumber, passwordAccount);
        if (account != null) {
            if (account.getTransactions() == null || account.getTransactions().isEmpty()) {
                System.out.println("No transactions found for this account.");
                return;
            }
            System.out.println("Transactions for Account Number: " + account.getAccountNumber());
            for (Transaction tx : account.getTransactions()) {
                System.out.println(" - " + tx.getType() + ": " + tx.getAmount() + " (" + tx.getDescription() + ")");
            }
        } else {
            System.out.println("Account not found.");
        }
    }
    }

