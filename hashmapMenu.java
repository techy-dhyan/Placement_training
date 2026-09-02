import java.util.*;
public interface hashmapMenu {
    static HashMap<String, Integer> map = new HashMap<>();

    static void add_item(String item, int price){
        map.put(item,price);
    }

    static void display_items(){
        for (String item : map.keySet()){
            Integer price = map.get(item);
            System.out.println(item+": "+price);
        }
    }

    static void display_max(){
        int max = 0;
        for (String item : map.keySet()){
            Integer price = map.get(item);
            Integer max = Math.max(max,price);
        }
        System.out.println("Max price : "+max);
    }
    public static void main(String[] args){
        add_item("IDLY",10);
        add_item("DOSA",40);
        add_item("POROTTA",15);
        add_item("BIRYANI",100);
        add_item("KUSKA",60);
        add_item("KALAKI",20);

        display_items();
        display_max();
    }
}
