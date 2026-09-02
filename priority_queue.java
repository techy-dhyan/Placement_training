import java.util.PriorityQueue;

class Interview{
    int panel_no;
    String interviewer;
    int count;
    Interview(int panel_no, String interviewer, int count){
        this.panel_no = panel_no;
        this.interviewer = interviewer;
        this.count = count;
    }
}


public class priority_queue {
    public static void main(String[] args){
        Interview ip1 = new Interview(1,"AA",2);
        Interview ip2 = new Interview(2,"BB",3);
        Interview ip3 = new Interview(3,"CC",1);
        Interview ip4 = new Interview(4,"DD",4);
        Interview ip5 = new Interview(5,"EE",5);
        PriorityQueue<Interview> queue = new PriorityQueue<>(
            (a,b) -> a.count - b.count
        );
        queue.offer(ip1);
        queue.offer(ip2);
        queue.offer(ip3);
        queue.offer(ip4);
        queue.offer(ip5);
        while(!queue.isEmpty()){
            Interview i = queue.poll();
            System.out.println(i.count);
        }
    }
}
