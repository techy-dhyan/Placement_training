package Bank_tasks;

class customer_6{
    int acc_no;
    String name;
    long mobile;
    String acc_type;
    float balance;

    customer_6(int acc_no, String name, long mobile, String acc_type, float balance){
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
}
public class task10 {
    public static void main(String[] args) {
        customer_6 c1 = new customer_6(1001, "Arun", 9009990009L, "Savings", 25000);
        c1.displayDetails();
        c1.setMobile(9876543210L);
        System.out.println("Updated Mobile: " + c1.getMobile());
        c1.deposit(5000);
        System.out.println("Updated Balance after deposit: " + c1.getBalance());
        c1.withdraw(3000);
        System.out.println("Updated Balance after withdrawal: " + c1.getBalance());
    }
}
