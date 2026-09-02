import java.util.*;

public class hashmap_frequency {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        Map<Character, Integer> map = new TreeMap<>();
        int n = a.length();
        for (int i = 0;i<n;i++){
            map.put(a.charAt(i),map.getOrDefault(a.charAt(i),0) + 1);
        }
        System.out.println(map);
    }
}
