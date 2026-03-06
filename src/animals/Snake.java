package animals;

public class Snake extends Reptile{

    public Snake(String name, int age) {
        super(name, age, "뱀", "육류");
    }

    @Override
    public void makeSound() {
        System.out.println("뱀뱀");
    }
}
