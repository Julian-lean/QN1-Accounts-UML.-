public class SavingsAccount extends Account {

    private double rate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (balance - amount >= 0) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void addInterest() {
        balance += balance * rate / 100;
    }
}

public class CurrentAccount extends Account {

    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        if (balance - amount >= -overdraft) {
            balance -= amount;
            return true;
        }
        return false;
    }
}