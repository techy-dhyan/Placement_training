package day4;
import java.util.Scanner;

class InvalidMarkException extends Exception {
    InvalidMarkException(String m){
        super(m);
    }
}
class mark {
    void validate (int marks) throws Exception{
        try {
            if (marks < 0 || marks > 100) {
                throw new InvalidMarkException("Invalid marks");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
}
public class studentmark {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();
        mark m = new mark();
        try {
            m.validate(marks);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
