import java.util.*;

public class set_task2 {
    public static void main(String[] args) {
        String[] atm = {"A101", "A102", "A103", "A101", "A104", "A105", "A103", "A106"};
        String[] online = {"A101", "A103", "A105", "A107", "A108"};
        String[] blocked = {"A103", "A108"};
        String[] suspicious = {"A101", "A103", "A105", "A107"};

        Set<String> seen = new HashSet<>();
        Set<String> duplicates = new HashSet<>();

        for (String account : atm) {
            if (!seen.add(account)) {
                duplicates.add(account);
            }
        }

        Set<String> onlineSet = new HashSet<>(Arrays.asList(online));
        Set<String> blockedSet = new HashSet<>(Arrays.asList(blocked));
        Set<String> suspiciousSet = new HashSet<>(Arrays.asList(suspicious));

        Set<String> result = new HashSet<>();

        for (String account : duplicates) {
            if (onlineSet.contains(account) &&
                !blockedSet.contains(account) &&
                suspiciousSet.contains(account)) {
                result.add(account);
            }
        }

        System.out.println(result);
    }
}