package animals;
// 강아지 클래스
public class Dog extends Mammal {
    // 생성자
    public Dog (String name, int age) {
        super(name, age, "강아지", "육류");
    }

    // 강아지 울음소리 오버라이딩
    @Override
    public void makeSound() {
        System.out.println("멍멍");
    }

}
