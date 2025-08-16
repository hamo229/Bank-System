package model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import service.BankService;

public class Account implements Serializable {
    private String accountNumber;
    private AccountType type;
    private String password;
    private double balance;
   

    public Account(String accountNumber, String password, AccountType type) {
        this.accountNumber = accountNumber;
        this.password = password;
        this.type = type;
        this.balance = 0;
        
    }


    public void deposit(double amount, String description) {
        this.balance += amount;
        BankService.transactions.putIfAbsent(accountNumber, new ArrayList<Transaction>());
        BankService.transactions.get(accountNumber).add(new Transaction(accountNumber, amount, TransactionType.DEPOSIT, description));
      
    }

    public boolean  withdraw(double amount, String description) {
        if(amount <= balance) {
            this.balance -= amount;
            BankService.transactions.putIfAbsent(accountNumber, new ArrayList<Transaction>());
            BankService.transactions.get(accountNumber).add(new Transaction(accountNumber, amount, TransactionType.WITHDRAWAL, description));
            return true;
        }
        return false;
    }

        
    public String getPassword() {
        return password;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public AccountType getType() {
        return type;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return BankService.transactions.get(accountNumber);
    }
}
