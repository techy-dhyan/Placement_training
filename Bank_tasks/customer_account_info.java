package Bank_tasks;

class customer{
    int acc_no;
    String name;
    long mobile;
    String acc_type;
    float balance;

    customer(int acc_no, String name, long mobile, String acc_type, float balance){
        this.acc_no = acc_no;
        this.name = name;
        this.mobile = mobile;
        this.acc_type = acc_type;
        this.balance = balance;
    }

    void display(){
        System.out.println("Account info: ");
        System.out.println("Name: " + name);
        System.out.println("Account number: " + acc_no);
        System.out.println("Account type: " + acc_type);
        System.out.println("Contact: " + mobile);
        System.out.println("Balance: " + balance);
    }
}
public class customer_account_info {
    public static void main(String[] args) {
        customer c1 = new customer(1001, "Arun", 9009990009L, "Savings", 25000);
        customer c2 = new customer(1002, "Kumar", 9890002673L, "Savings", 50000);
        System.out.println("Customer 1: ");
        c1.display();
        System.out.println("Customer 2: ");
        c2.display();
    }
}
