package animals;

public class Penguin extends Bird{

    public Penguin(String name, int age) {
        super(name, age, "펭귄", "어류");
    }

    @Override
    public void makeSound() {
        System.out.println("펭귄펭귄");
    }

}
