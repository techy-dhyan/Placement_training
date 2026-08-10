// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements: ");
        for (int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int c = 0;
        int s = 0;
        // using swapping
        /*
        while (s<n){
            if (arr[s] % 2 != 0){
                int temp = arr[s];
                arr[s] = arr[c];
                arr[c] = temp;
                c++;
                s++;
            }
            else s++;
        }
        */
        // using sliding
        while (s<n){
            if (arr[s] % 2 != 0){
                int temp = arr[s];
                for (int i = s;i > c;i--){
                    arr[i] = arr[i-1];
                }
                arr[c] = temp;
                c++;
                s++;
            }
            else s++;
        }
        System.out.println("After swapping");
        for (int i:arr){
            System.out.print(i + " ");
        }
    }
}