package Aug24;

import java.util.*;
public class StackExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the stack:");;
        Stack<Integer> stack = new Stack<>();
        System.out.println("1. Push");
        System.out.println("2. Pop");
        System.out.println("3. Peek");
        System.out.println("4. isEmpty");
        System.out.println("-1. Exit");
        while(true){
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                System.out.print("Enter the element to push: ");
                int element = sc.nextInt();
                System.out.println(stack.push(element));
                break;
            case 2:
                try{
                    System.out.println(stack.pop());
                } catch (EmptyStackException e) {
                    System.out.println("Stack is empty");
                }
                break;
            case 3:
                try{
                    System.out.println(stack.peek());
                } catch (Exception e) {
                    System.out.println("Stack is empty");
                }
                break;
            case 4:
                System.out.println("Is stack empty? " + stack.isEmpty());
                break;
            case -1:
                System.exit(0);
            default:
                System.out.println("Invalid choice!");
        }
    }
}
}