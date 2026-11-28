package c01_bankaccount;

public class Account {
    private int number;
    private double balance; //the money in the bank
    private String customerName;
    private String customerEmail;
    private String customerPhone;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public void depositFunds(double depositAmount){ //add money to balance (balance++) and prints
        if (depositAmount <= 0) {
            System.out.println("Invalid amount");
            return;
        }
        balance += depositAmount;
        System.out.println(balance);
    }

    public void withdrawFunds(double withdrawFunds){
        if (withdrawFunds <= 0) {
            System.out.println("Invalid amount");
            return;
        }
        if (withdrawFunds > balance){
            System.out.println("Insufficient Funds!! \n The Balance: " + balance);
            return;
        }
        balance -= withdrawFunds;
        System.out.println("Remain balance: "+balance);
    }
}
