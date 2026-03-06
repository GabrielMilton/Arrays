public class Astronout {

    public String name;
    public int eyes;

    //todo make a controntor for astro class that gives the instance varibles some defult values
    //todo: make a printo infro that prints everything

    public Astronout(){
        name = "Toby";
        eyes = 212;
        Printinfo();
    }

    public void Printinfo(){
        System.out.println("Hi my name is " + name + " and I have " + eyes + " eyes");
    }
}
