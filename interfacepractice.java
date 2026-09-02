interface Animal{
    void cat();
    void dog();
}
public class interfacepractice {
    public static void main(String[] args){
        Animal a = new Animal() {
            @Override
            public void cat(){ System.out.println("Meow");}

            @Override
            public void dog(){ System.out.println("Wof wof");}
        };
        a.cat();
        a.dog();
    }
}
