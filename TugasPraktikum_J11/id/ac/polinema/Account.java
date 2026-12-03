package TugasPraktikum_J11.id.ac.polinema;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private String accountNumber;
    private Customer owner;
    private double balance;
    private List<Transaction> history = new ArrayList<>();

    public boolean deposit (double amount){
        if (amount <=0) {
            return false;
        }
        balance += amount;
        history.add(new Transaction(TransactionType.DEPOSIT, amount));
        return true;
    }

    public void withdraw(double amount) throws InsufficientBalanceException{
        if (!canWithdraw(amount)) {
            throw new InsufficientBalanceException(accountNumber + ": insufficent balance for a withdraw of " + amount);
        }
        balance -= amount;
        history.add(new Transaction(TransactionType.WITHDRAW, amount));
    }

    public Account(String accountNumber, Customer owner, double balance){
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }

    public abstract double monthlyFee();

    public String getAccountNumber(){
        return accountNumber;
    }

    public Customer getOwner(){
        return owner;
    }

    public double getBalance(){
        return balance;
    }

    protected boolean canWithdraw(double amount) {
        return amount > 0 && amount <= balance;
    }

    public void printInfo(){
        System.out.println(accountNumber + " - " + owner.getName() + " - balance: " +balance);
    }

    
    public boolean deposit (double amount, String note) {
        if (!deposit(amount)) {
            return false;
        }
        System.out.println(accountNumber + " deposit note: " + note);
        return true;
    }

    public List<Transaction> getHistory(){
        return history;
    }
}
