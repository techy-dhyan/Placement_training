package Bank_tasks;

class customer_information{
    static String bank_name = "MARIAMMAN BANK";
    int acc_no;
    String name;
    long mobile;
    String acc_type;
    float balance;

    customer_information(int acc_no, String name, long mobile, String acc_type, float balance){
        this.acc_no = acc_no;
        this.name = name;
        this.mobile = mobile;
        this.acc_type = acc_type;
        this.balance = balance;
    }
}
public class task3 {
    public static void main(String[] args) {
        customer_information c1 = new customer_information(1001, "Arun", 9009990009L, "Savings", 25000);
        customer_information c2 = new customer_information(1002, "Kumar", 9890002673L, "Savings", 50000);
        System.out.println("Customer 1: ");
        System.out.println("Bank Name: " + customer_information.bank_name);
        System.out.println("Account Number: " + c1.acc_no);
        System.out.println("Name: " + c1.name);
        System.out.println("Mobile: " + c1.mobile);
        System.out.println("Account Type: " + c1.acc_type);
        System.out.println("Balance: " + c1.balance);

        System.out.println("\nCustomer 2: ");
        System.out.println("Bank Name: " + customer_information.bank_name);
        System.out.println("Account Number: " + c2.acc_no);
        System.out.println("Name: " + c2.name);
        System.out.println("Mobile: " + c2.mobile);
        System.out.println("Account Type: " + c2.acc_type);
        System.out.println("Balance: " + c2.balance);
    }
}
