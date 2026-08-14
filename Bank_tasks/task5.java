package Bank_tasks;

class customer_2{
    int acc_no;
    String name;
    long mobile;
    String acc_type;
    float balance;

    customer_2(int acc_no, String name, long mobile, String acc_type, float balance){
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
}

public class task5 {
    public static void main(String[] args) {
        customer_2 c1 = new customer_2(1001, "Arun", 9009990009L, "Savings", 25000);
        customer_2 c2 = new customer_2(1002, "Kumar", 9890002673L, "Savings", 50000);
        System.out.println("Customer 1 Details:");
        System.out.println("Account Number: " + c1.getAcc_no());
        System.out.println("Name: " + c1.getName());
        System.out.println("Mobile: " + c1.getMobile());
        System.out.println("Account Type: " + c1.getAcc_type());
        System.out.println("Balance: " + c1.getBalance());
}
}
