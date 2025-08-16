package service;

import java.util.*;
import model.*;

public class BankService {
    private Map<String, Customer> customers;
    private Map<String, Account> accounts;
    public static Map<String, List<Transaction>> transactions;

    public BankService() {
        this.customers = new HashMap<>();
        this.accounts = new HashMap<>();
        this.transactions = new HashMap<>();
        loadData();
    }
    
    private void loadData() {
        List<Customer> customerList = FileDataService.loadCustomers();
        for (Customer c : customerList) {
            customers.put(c.getId(), c);
        }
        List<Account> accountList = FileDataService.loadAccounts();
        for (Account a : accountList) {
            accounts.put(a.getAccountNumber(), a);
        }
        Map<String, List<Transaction>> transactionList = FileDataService.loadTransactions();
        for (Map.Entry<String, List<Transaction>> entry : transactionList.entrySet()) {
            String accountNum = entry.getKey();
            List<Transaction> txns = entry.getValue();
            transactions.put(accountNum, new ArrayList<>());
            transactions.get(accountNum).addAll(txns);
        }
    }

    public Customer getCustomer(String customerId,String password) {
        Customer customer = customers.get(customerId);
        if (customer != null && customer.getPassword().equals(password)) {
            return customer;
        }
        return null;
    }

    public Account getAccount(String accountNumber,String password) {
        Account account = accounts.get(accountNumber);
        if (account != null && account.getPassword().equals(password)) {
            return account;
        }
       
        return null;
    }

    public boolean createCustomer(String id, String password, String name, String address, String phone) {

        if (customers.containsKey(id)) {
            return false; // Customer with this ID already exists
        }

        Customer customer = new Customer(id, password, name, address, phone);
        customers.put(id, customer);
        FileDataService.saveCustomers(new ArrayList<>(customers.values()));
        return true;    
    }

    public boolean  createAccount(String customerId,String passwordCustomers, String accountNumber, String passwordAccount, AccountType type) {
        if (customers.containsKey(customerId) && customers.get(customerId).getPassword().equals(passwordCustomers)) {
       if (accounts.containsKey(accountNumber)) {
        System.out.println("Account with this number already exists");
            return false; 
        }
            Account account = new Account(accountNumber, passwordAccount, type);
            customers.get(customerId).addAccount(account);
            accounts.put(accountNumber, account);
            FileDataService.saveAccounts(new ArrayList<>(accounts.values()));
            return true;
        }
        System.out.println("Invalid customer ID or password");
        return false;
    }
    

   
    public void deposit(String accountNumber, double amount, String description) {
        if (accounts.containsKey(accountNumber)) {
            accounts.get(accountNumber).deposit(amount, description);
            FileDataService.saveCustomers(new ArrayList<Customer>(customers.values()));
            FileDataService.saveAccounts(new ArrayList<Account>(accounts.values()));
            FileDataService.saveTransactions(transactions);
        }
    }
    public void withdraw(String accountNumber, double amount, String description) {
        if (accounts.containsKey(accountNumber)) {
            accounts.get(accountNumber).withdraw(amount, description);
            FileDataService.saveCustomers(new ArrayList<Customer>(customers.values()));
            FileDataService.saveAccounts(new ArrayList<>(accounts.values()));
            FileDataService.saveTransactions(transactions);
        }
    }
    
}
