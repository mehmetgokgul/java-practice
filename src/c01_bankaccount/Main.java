package c01_bankaccount;

public class Main {
    static void main() {

        Account account = new Account();

        account.withdrawFunds(100);     // ❌ Insufficient Funds, bakiye 0.0
        account.depositFunds(2000);     // ✅ 2000.0
        account.withdrawFunds(1500);    // ✅ Remain balance: 500.0
        account.withdrawFunds(500);     // ✅ Remain balance: 0.0 (tam bakiye serbest)
        account.withdrawFunds(1);       // ❌ Insufficient Funds, bakiye 0.0

        account.depositFunds(100.25);   // ✅ 100.25
        account.withdrawFunds(50.5);    // ✅ Remain balance: 49.75
        account.withdrawFunds(49.75);   // ✅ Remain balance: 0.0
        account.withdrawFunds(0.25);    // ❌ Insufficient Funds, bakiye 0.0

        account.setCustomerName("Ali Veli");
        account.setCustomerEmail("xyz@hotmail.com");
        account.setCustomerPhone("1231231");
        account.setNumber(5);// ⚠️ setBalance(0) çağırma, son bakiyeyi görmek istiyoruz

        System.out.println("name: " + account.getCustomerName()
                + "\nbalance: " + account.getBalance()
                + "\nemail: " + account.getCustomerEmail()
                + "\nphone: " + account.getCustomerPhone()
                + "\nnumber: " + account.getNumber());
    }

}
