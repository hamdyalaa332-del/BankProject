package bank;

public class SavingsAccount extends BankAccount implements Transferable {

    public SavingsAccount(int accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance in savings account");
        }
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }

    @Override
    public void transfer(BankAccount toAccount, double amount) {
        if (amount <= balance) {
            withdraw(amount);
            toAccount.deposit(amount);
        }
    }
}