import java.util.*;

public class map_student_record {
    static Map<Integer, Integer> map = new HashMap<>();

    static void add_mark(int id, int mark){
        map.put(id,mark);
    }

    static void search_id(int id) {
        if (map.containsKey(id)) {
            System.out.println("Marks: " + map.get(id));
        } else {
            System.out.println("Student not found");
        }
    }

    static void update_mark(int id, int mark) {
        if (map.containsKey(id)) {
            map.put(id, mark);
            System.out.println("Marks updated");
        } else {
            System.out.println("Student not found");
        }
    }

    static void highest_mark() {
        int highestId = -1;
        int highestMark = -1;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > highestMark) {
                highestMark = entry.getValue();
                highestId = entry.getKey();
            }
        }

        System.out.println("Student ID: " + highestId);
        System.out.println("Highest Mark: " + highestMark);
    }

    static void display_more_than_75() {
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 75) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }

    static void average() {
        int sum = 0;

        for (int mark : map.values()) {
            sum += mark;
        }

        if (map.size() > 0) {
            System.out.println("Average: " + (double) sum / map.size());
        } else {
            System.out.println("No students");
        }
    }

    static void check_student(int id) {
        if (map.containsKey(id)) {
            System.out.println("Student exists");
        } else {
            System.out.println("Student does not exist");
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("MENU: \n1. Add student mark \n2. Search \n3. Update \n4. Highest mark \n5. Display more than 75 \n6. Average \n7. Check if student exist \n8. Exit");
        while (true) {
            System.out.println("Enter your choice: ");
            int op = sc.nextInt();
            switch (op){
                case 1:
                    System.out.println("Enter student id: ");
                    int id = sc.nextInt();
                    System.out.println("Enter student marks: ");
                    int mark = sc.nextInt();
                    add_mark(id,mark);
                    break;
                case 2:
                    System.out.print("Enter id to search: ");
                    id = sc.nextInt();

                    search_id(id);
                    break;

                case 3:
                    System.out.print("Enter student id: ");
                    id = sc.nextInt();

                    System.out.print("Enter new marks: ");
                    mark = sc.nextInt();

                    update_mark(id, mark);
                    break;

                case 4:
                    highest_mark();
                    break;

                case 5:
                    display_more_than_75();
                    break;

                case 6:
                    average();
                    break;

                case 7:
                    System.out.print("Enter student id: ");
                    id = sc.nextInt();

                    check_student(id);
                    break;

                case 8:
                    System.out.println("Exit");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
