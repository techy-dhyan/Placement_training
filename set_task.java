import java.util.*;

public class set_task {
    public static void main(String[] args) {
        String[] registeredCustomers = {"C101", "C102", "C103", "C101", "C104", "C105", "C103", "C106"};
        String[] todayPurchases = {"C101", "C103", "C107", "C108"};

        Set<String> seen = new HashSet<>();
        Set<String> duplicates = new HashSet<>();

        for (String customer : registeredCustomers) {
            if (!seen.add(customer)) {
                duplicates.add(customer);
            }
        }

        Set<String> result = new HashSet<>();

        for (String customer : todayPurchases) {
            if (duplicates.contains(customer)) {
                result.add(customer);
            }
        }

        System.out.println(result);
    }
}

