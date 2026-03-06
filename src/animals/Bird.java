package animals;

public abstract class Bird extends Animal implements Flyable {
    // 생성자
    protected Bird(String name, int age, String type, String wantFood) {
        super(name, age, type, wantFood);
    }


    @Override
    public void fly() {
        System.out.println(this.getName() + "가 날아오릅니다");
    }
}
