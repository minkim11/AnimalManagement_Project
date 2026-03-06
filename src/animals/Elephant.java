package animals;

public class Elephant extends Mammal{

    public Elephant(String name, int age) {
        super(name, age, "코끼리", "식물");
    }

    @Override
    public void makeSound() {
        System.out.println("뿌우");
    }
}
