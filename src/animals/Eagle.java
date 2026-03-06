package animals;

public class Eagle extends Bird{

    public Eagle(String name, int age) {
        super(name, age, "독수리", "육류");
    }

    @Override
    public void makeSound() {
        System.out.println("독술독술");
    }
}
