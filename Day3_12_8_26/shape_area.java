package Day3_12_8_26;

class Shape{
    void area(){
        System.out.println("Calculating area...");
    }
    void area(int side){
        System.out.println("Area of square: " + (side * side));
    }
    void area(int length, int breadth){
        System.out.println("Area of rectangle: " + (length * breadth));
    }
    void area(double radius){
        System.out.println("Area of circle: " + (3.14 * radius * radius));
    }
    void area(float a, int base, int height){
        System.out.println("Area of triangle: " + (a * base * height));
    }
}
public class shape_area {
    public static void main(String[] args) {
        Shape shape = new Shape();
        shape.area();
        shape.area(5);
        shape.area(4, 6);
        shape.area(3.0);
        shape.area(0.5f, 4, 6);
    }
}
