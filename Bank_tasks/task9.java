package Bank_tasks;

class customer_5{
    int acc_no;
    String name;
    long mobile;
    String acc_type;
    float balance;

    customer_5(int acc_no, String name, long mobile, String acc_type, float balance){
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
}
public class task9 {
    public static void main(String[] args) {
        customer_5 c1 = new customer_5(1001, "Arun", 9009990009L, "Savings", 25000);
        System.out.println("Customer Details:");
        System.out.println("Account Number: " + c1.getAcc_no());
        System.out.println("Name: " + c1.getName());
        System.out.println("Mobile: " + c1.getMobile());
        System.out.println("Account Type: " + c1.getAcc_type());
        System.out.println("Balance: " + c1.getBalance());
        c1.setMobile(9876543210L);
        System.out.println("Updated Mobile: " + c1.getMobile());
        c1.deposit(5000);
        System.out.println("Updated Balance after deposit: " + c1.getBalance());
        c1.withdraw(10000);
        System.out.println("Updated Balance after withdrawal: " + c1.getBalance());
    }
}
