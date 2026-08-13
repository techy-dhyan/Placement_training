package day4;
import java.util.Scanner;

class handleexception extends Exception {

    public handleexception(int age) {
        try {
        if (age < 18) {
            throw new IllegalArgumentException("Not eligible");
        }
        else {
            System.out.println("Eligible");
        }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
    }
    }
}

public class Customexception{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        handleexception o = new handleexception(age);      
    }
}
