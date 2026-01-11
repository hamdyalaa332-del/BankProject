package bank;

public class CurrentAccount extends BankAccount implements Transferable {

    public CurrentAccount(int accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance in current account");
        }
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }

    @Override
    public void transfer(BankAccount toAccount, double amount) {
        if (amount <= balance) {
            withdraw(amount);
            toAccount.deposit(amount);
        }
    }
}
