package Day3_12_8_26;

class BankAccount {
    void deposit(double amount){
        System.out.println("Depositing: " + amount);
    }
    void deposit(double amount, String accountType){
        System.out.println("Depositing: " + amount + " to " + accountType + " account");
    }
    void deposit(double amount, String accountType, int id){
        System.out.println("Depositing: " + amount + " to " + accountType + " account with ID: " + id);
    }
}
class saving extends BankAccount {
    void interest(double amount){
        System.out.println("Calculating interest for saving account on: " + amount);
    }
}
class current extends BankAccount {
    void interest(double amount){
        System.out.println("Calculating interest for current account on: " + amount);
    }
}
public class bank {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(1000);
        account.deposit(2000, "saving");
        account.deposit(3000, "current", 12345);

        saving savingAccount = new saving();
        savingAccount.interest(5000);

        current currentAccount = new current();
        currentAccount.interest(7000);
    }
}
