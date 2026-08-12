package Day3_12_8_26;

public class exceptionhandle {
    public static void main(String[] args){
        int a = 10;
        int b = 5;
        int c;
        int[] arr = {1,2,3,4,5};
        try {
            c = a / b;
            System.out.println("Result: " + c);
            System.out.println("Array element: " + arr[5]);
        } catch (ArithmeticException e) {
            System.out.println("Division by zero is not allowed.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds.");
        }
    }
}
