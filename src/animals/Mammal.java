package animals;

public abstract class Mammal extends Animal implements Swimmable{

    protected Mammal(String name, int age, String type, String wantFood) {
        super(name, age, type, wantFood);
    }

    @Override
    public void swim() {
        System.out.println(this.getName() + "가 헤엄칩니다.");
    }
}
