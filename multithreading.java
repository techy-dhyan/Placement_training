import java  .util.*;

class Threading implements Runnable{
    String name;
    Threading(String name)
    { this.name = name;}

    @Override
    public void run1(){
        System.out.println(name);
    }

}
public class multithreading {
    public static void main(String[] args){
        Threading t1 = new Threading("hiiiii");
        Threading t2 = new Threading("Varun");
        Thread t3 = new Thread(t1);
        t3.start();
    }
}
