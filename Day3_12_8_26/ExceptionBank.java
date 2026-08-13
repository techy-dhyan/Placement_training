package Day3_12_8_26;

class Bank {
    int id;
    int balance;
    Bank(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account number: " + id + " with balance: " + balance);
    }

    void withdraw(int amount) {
        try {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrawal successful");
            } else {
                throw new IllegalArgumentException("Insufficient funds!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

public class ExceptionBank {
    public static void main(String[] args) {
        Bank myAccount = new Bank(101, 500);
        myAccount.display();
        myAccount.withdraw(200);
        myAccount.display();
        myAccount.withdraw(400);
    }
}   