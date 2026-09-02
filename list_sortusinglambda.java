import java.util.*;
public class list_sortusinglambda {
    public static void main(String[] args){
        List<Integer> list = new ArrayList<>(List.of(1,5,2,4,9,6));
        /*Collections.sort(list, new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b) {
                return a - b;
            }
        });*/
        Collections.sort(list,(Integer a, Integer b) -> a - b);
        System.out.println(list);
    }
}
