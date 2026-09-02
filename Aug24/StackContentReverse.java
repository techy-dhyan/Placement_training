package Aug24;

import java.util.Scanner;
import java.util.Stack;

public class StackContentReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<String> s1 = new Stack<>();
        Stack<Character> s2 = new Stack<>();
        int n = sc.nextInt();
        for (int i = 0;i<=n;i++){
            s1.push(sc.nextLine());
        }
        for (int i = 0;i<=n;i++){
            String str = s1.get(i);
            for (int j = 0;j<str.length();j++){
                s2.push(str.charAt(j));
            }
            s2.push(' ');
        }
        while (!s2.isEmpty()){
            System.out.print(s2.pop());
        }
    }
}
