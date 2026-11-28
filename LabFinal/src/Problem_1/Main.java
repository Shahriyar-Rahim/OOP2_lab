package Problem_1;

interface Payable{
    void processPayment(double amount);
}

abstract class Account implements Payable{
    String accHolder;
    double balance;

    static int totalAccount = 0;

    public Account(String accHolder, double balance) {
        this.accHolder = accHolder;
        this.balance = balance;
        totalAccount++;
    }

    public final void displayInfo() {
        System.out.println("Account Holder Name: " + accHolder + "\nBanalce: " + balance);
    }
}

class SavingAccount extends Account {
    double interestRate;

    public SavingAccount(String ah, double bal, double interestRate) {
        super(ah, bal);
        this.interestRate = interestRate;
    }

    @Override
    public void processPayment(double amount) {
        double fee = 2.50;

        if(balance >= (amount + fee)) {
            balance -= (amount + fee);
            System.out.println("Payment of $" + amount + " processed with $" + fee + " fee");
        } else {
            System.out.println("Insufficient Funds");
        }
    }

    public void applyInterest() {
        double interest = balance * ( interestRate / 100.00);
        balance += interest;
        System.out.println("Applied " + interestRate + "% interest: +$" + interest);
    }
}


public class Main {
    static void main(String[] args) {
        Account ac = new SavingAccount("Abdul", 1000, 0.83);
        ac.displayInfo();
        ac.processPayment(300);
        //ac.applyInterest(); is is an error --> UNDEFINED

        if(ac instanceof SavingAccount){
            SavingAccount acc = (SavingAccount) ac;
            acc.applyInterest();
        }
        ac.displayInfo();
        System.out.println("Total accounts Initialized: " + Account.totalAccount);

    }
}
