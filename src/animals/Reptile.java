package animals;

public abstract class Reptile extends Animal implements RunAway{

    protected Reptile(String name, int age, String type, String wantFood) {
        super(name, age, type, wantFood);
    }

    @Override
    public void runAway() {
        System.out.println(this.getName() + "가 도망칩니다.");
    }
}
