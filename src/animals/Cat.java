package animals;
// 고양이 클래스
public class Cat extends Animal {

    // 생성자
    public Cat (String name, int age) {
        super(name, age);
    }

    // 고양이 울음소리 오버라이딩
    @Override
    public void makeSound() {
        System.out.println("야옹");
    }
}
