package Bank_tasks;
class bikes{
    String bike;
    int cc;

    bikes(String bike){
        this.bike = bike;
    }
    bikes(String bike, int cc){
        this.bike = bike;
        this.cc = cc;
    }
}

public class constructor_overloading {
    public static void main(String[] args) {
        
        bikes b1 = new bikes("Triumph Scrambler");
        bikes b2 = new bikes("NS 200", 200);
        System.out.println(b1.bike);
        System.out.println(b2.bike + " cc : " + b2.cc);
    }
}
