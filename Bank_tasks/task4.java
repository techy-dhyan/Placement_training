package Bank_tasks;

class customer_information_protected{
    static String bank_name = "MARIAMMAN BANK";
    private int acc_no;
    private String name;
    private long mobile;
    private String acc_type;
    private float balance;

    customer_information_protected(int acc_no, String name, long mobile, String acc_type, float balance){
        this.acc_no = acc_no;
        this.name = name;
        this.mobile = mobile;
        this.acc_type = acc_type;
        this.balance = balance;
    }
}
public class task4 {
    public static void main(String[] args) {
        customer_information_protected c1 = new customer_information_protected(1001, "Arun", 9009990009L, "Savings", 25000);
        customer_information_protected c2 = new customer_information_protected(1002, "Kumar", 9890002673L, "Savings", 50000);
        System.out.println("Customer 1: ");
        System.out.println("Bank Name: " + c1.bank_name);
        System.out.println("\nCustomer 2: ");
        System.out.println("Bank Name: " + c2.bank_name);
    }
}
