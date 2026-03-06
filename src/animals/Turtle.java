package animals;

public class Turtle extends Reptile{

    public Turtle(String name, int age) {
        super(name, age, "거북이", "어류");
    }

    @Override
    public void makeSound() {
        System.out.println("거북거북");
    }
}
