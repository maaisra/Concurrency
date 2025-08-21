public class BankAccount {

    private double balance = 0.0 ;

    public double getBalance(){
        return this.balance;
    }
    
    public synchronized void deposit(double amount){
        balance += amount ;
    }

    public synchronized void withdraw(double amount){
        if (balance >= amount) {
            balance -= amount;   
        }
    }
    
}
