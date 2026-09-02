import java.util.Scanner;
public class convertstringtoint {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        int n = 0;
        for (int i = 0;i < input.length();i++){
            n = n * 10 + (input.charAt(i) - '0');
        }
        System.out.println("The integer value is: " + n);
    }
}
