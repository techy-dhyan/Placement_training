import java.util.LinkedList;
import java.util.Scanner;
import java.util.*;

class printer{
    String name;
    String task;
    printer(String name, String task){
        this.name = name;
        this.task = task;
    }
    void display(){
        System.out.println("Printer: "+name+" Task: "+task);
    }
}
public class printerqueue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        printer p1 = new printer("Canon", "Doc 1");
        printer p2 = new printer("Dell", "Doc 2");
        printer p3 = new printer("FC", "Assignment");
        printer p4 = new printer("Canon 2", "Docs 3");
        printer p5 = new printer("Dell 2", "Xerox");
        printer[] p = {p1,p2,p3,p4,p5};
        Queue<printer> queue = new LinkedList<>();
        for (int i = 0;i<p.length;i++){
            int opt = sc.nextInt();
            queue.offer(p[opt-1]);
        }
        for (int i = 0;i<p.length;i++){
            queue.poll().display();
        }
    }
}
