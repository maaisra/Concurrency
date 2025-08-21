public class Withdrawer implements Runnable {

    BankAccount bankAccount;
    double value;
    int round;

    public Withdrawer(BankAccount bankAccount, double value, int round){
        this.bankAccount = bankAccount;
        this.value = value;
        this.round = round;
    }

    @Override
    public void run() {
        for (int i = 0; i < round; i++) {
            bankAccount.withdraw(value);
        }
    }
}
