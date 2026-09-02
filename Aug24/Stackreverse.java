package Aug24;

import java.util.*;

public class Stackreverse {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Stack<String> s1 = new Stack<>();
    Stack<String> s2 = new Stack<>();
    int n = sc.nextInt();
    for (int i = 0;i<=n;i++){
        s1.push(sc.nextLine());
    }
    while (!s1.isEmpty()){
        s2.push(s1.pop());
    }
    for (int i = 0;i<n;i++){
        System.out.println(s2.get(i));
    }
}
}
