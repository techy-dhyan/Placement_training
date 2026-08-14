package day4;
import java.util.Scanner;
class LenghtException extends Exception {
    LenghtException(String m){
        super(m);
    }
}
class passwordcheck {
    void validate (String password) throws Exception{
        try {
            if (password.length() < 8){
                throw new LenghtException("Password should contain more than 8 characters ");
            }
        }catch (Exception e){
            e.printStackTrace();
            throw e;
}
    }
}
public class password{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your password: ");
        String password = sc.nextLine();
        passwordcheck p = new passwordcheck();
        try {
            p.validate(password);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
