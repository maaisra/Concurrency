public class Depositor implements Runnable {

    BankAccount bankAccount;
    double value;
    int round;

    public Depositor(BankAccount deposit, double value, int round){
        this.bankAccount = deposit;
        this.value = value;
        this.round = round;
    }

    @Override
    public void run() {
        for (int i = 0; i < round; i++) {
            bankAccount.deposit(value);
        }
    }
}
