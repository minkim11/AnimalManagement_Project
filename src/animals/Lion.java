package animals;

public class Lion extends Mammal{

    public Lion(String name, int age) {
        super(name, age, "사자", "육류");
    }

    @Override
    public void makeSound() {
        System.out.println("어흥");
    }
}
