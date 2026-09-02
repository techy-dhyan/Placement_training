@FunctionalInterface
interface area_square{
    void calculate_area(int a);
}

@FunctionalInterface
interface area_rectangle{
    void calculate_area(int a , int b);
}

@FunctionalInterface
interface area_circle{
    void calculate_area(long r);
}

@FunctionalInterface
interface area_triangle{
    void calculate_area(int h, int b);
}
public class interface_lambda {
    public static void main(String[] args){
        area_square square = (int a) -> System.out.println(a*a);
        area_rectangle rectangle = (int a, int b) -> System.out.println(a*b);
        area_circle circle = (long r) -> System.out.println(3.14 * r * r);
        area_triangle triangle = (int h, int b) -> System.out.println(0.5 * h * b);
        square.calculate_area(5);
        rectangle.calculate_area(5,6);
        circle.calculate_area(5);
        triangle.calculate_area(5,4);
    }
}
