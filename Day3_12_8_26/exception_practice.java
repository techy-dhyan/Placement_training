package Day3_12_8_26;

import java.util.Scanner;

public class exception_practice {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two integers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        try{
            int c = a / b;
            System.out.println("Result: " + c);
        } catch (ArithmeticException e){
            System.out.println("Number cannot be divided by zero.");
        }
    }
}
