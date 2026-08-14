package Bank_tasks;

class customer_8{  
    static String bank_name = "MARIAMMAN BANK";
    int acc_no;
    String name;
    long mobile;
    String acc_type;
    float balance;

    customer_8(int acc_no, String name, long mobile, String acc_type, float balance){
        this.acc_no = acc_no;
        this.name = name;
        this.mobile = mobile;
        this.acc_type = acc_type;
        this.balance = balance;
    }
    int getAcc_no(){
        return acc_no;
    }
    String getName(){
        return name;
    }
    long getMobile(){
        return mobile;
    }
    String getAcc_type(){
        return acc_type;
    }
    float getBalance(){
        return balance;
    }
    void setMobile(long mobile){
        this.mobile = mobile;
    }
    void deposit(float amount){
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
    }
    void withdraw(float amount){
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance for withdrawal.");
            return;
        }
        balance -= amount;
    }
    void displayDetails(){
        System.out.println("Customer Details:");
        System.out.println("Account Number: " + getAcc_no());
        System.out.println("Name: " + getName());
        System.out.println("Mobile: " + getMobile());
        System.out.println("Account Type: " + getAcc_type());
        System.out.println("Balance: " + getBalance());
    }
    void bankDetails(){
        System.out.println("Bank Name: " + bank_name);
    }
}
public class task12 {
    public static void main(String[] args) {
        customer_8 c1 = new customer_8(1001, "Arun", 9009990009L, "Savings", 25000);
        customer_8 c2 = new customer_8(1002, "Kumar", 9890002673L, "Savings", 50000);
        c1.displayDetails();
        c1.bankDetails();
        c2.displayDetails();
        c2.bankDetails();
        c1.deposit(5000);
        c1.withdraw(10000);
        c1.displayDetails();
        c2.deposit(10000);
        c2.withdraw(20000);
        c2.displayDetails();
    }
    
}
