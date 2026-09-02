import java.util.*;
public class binaryqueue {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        queue.offer("1");
        for (int i = 1;i<=num;i++){
            String cur = queue.poll();
            System.out.println(cur);
            queue.offer(cur + "0");
            queue.offer(cur + "1");
        }
    }
}
