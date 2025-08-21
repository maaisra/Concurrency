import java.util.ArrayList;

public class TestRunnerBanktTest {
    public static void main(String[] args) {

        // สร้าง Shared State
        final BankAccount bankAccount = new BankAccount();

        // สร้างลิสต์เก็บเทรดทั้งหมด
        ArrayList<Thread> threads = new ArrayList<>();
        
        // กำหนดค่าพารามิเตอร์
        int num_depositor = 3;
        int num_withdrawer = 3;
        int value = 100;
        int round = 10000;


        for (int i = 0; i < num_depositor; i++) {
            Thread deposit = new Thread(new Depositor(bankAccount, value, round));
            threads.add(deposit);
        }
        
        for (int i = 0; i < num_withdrawer; i++) {
            Thread withdraw = new Thread(new Withdrawer(bankAccount, value, round));
            threads.add(withdraw);
        }

        // สั่งทำงาน
        for (Thread thread : threads) {
            thread.start();
        }

        // ทำงานจนเสร็จ
        try {
            for (Thread thread : threads) {
                thread.join();
            }
        } catch (Exception e) {
            // InterruptedException เป็น Checked Exception ที่ต้องจัดการ
            e.printStackTrace();
        }
        System.out.println("Excepted value : "+((num_depositor + value + round) - (num_withdrawer + value + round)));
        System.out.println("Real value : "+bankAccount.getBalance());
    }
}
