import java.util.*;
class Patient{
    String name;
    int severity;
    int arrival;
    int age;
    Patient(String name, int severity, int arrival, int age){
        this.name = name;
        this.severity = severity;
        this.arrival = arrival;
        this.age = age;
    }
}

public class patient_priority {

    static PriorityQueue<Patient> queue = new PriorityQueue<>(
        (a,b) -> {
            if (a.severity != b.severity) {
                return a.severity - b.severity;
            }
            if (a.arrival != b.arrival) return b.severity - a.severity;

            boolean aPriority = (a.age < 12 || a.age > 65);
            boolean bPriority = (b.age < 12 || b.age > 65);
            if (aPriority != bPriority) return aPriority ? -1 : 1;

            return a.name.compareTo(b.name);
        }
    );
    static void add_patient(String name, int severity, int arrival, int age){
        Patient p = new Patient(name, severity, arrival, age);
        queue.offer(p);
    }
    static void treat_next(){
        Patient p = queue.poll();
        System.out.println("Name: "+p.name+" Severity: "+p.severity+" Arrival: "+p.arrival+" Age: "+p.age);
    }
    static void peek_next(){
        Patient p = queue.peek();
        System.out.println("Name: "+p.name+" Severity: "+p.severity+" Arrival: "+p.arrival+" Age: "+p.age);
    }
    public static void main(String[] args){
        add_patient("AAAA", 3, 10, 8);
        add_patient("BBBB", 3, 5, 40);
        add_patient("CCCC", 5, 20, 30);

        treat_next();
        peek_next();
        treat_next();
        peek_next();
        treat_next();
    }
}
