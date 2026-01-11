package bank;

public class Main {
    public static void main(String[] args) {

        BankAccount acc1 = new SavingsAccount(1, "Habiba", 5000);
        BankAccount acc2 = new CurrentAccount(2, "Ali", 3000);

        acc1.deposit(1000);
        acc1.withdraw(2000);

        Transferable t = (Transferable) acc1;
        t.transfer(acc2, 1000);

        System.out.println(acc1.getAccountType() + " Balance: " + acc1.getBalance());
        System.out.println(acc2.getAccountType() + " Balance: " + acc2.getBalance());
    }
}
