package animals;

import java.util.Random;

public abstract class Animal {
    // 속성에 사용할 랜덤 객체 생성
    Random random = new Random();
    // 이름, 나이 변경 불가
    private final String name;
    private final int age;
    // 배고픔, 행복도 수치 랜덤 생성
    private int hunger = random.nextInt(100);
    private int happiness = random.nextInt(100);
    protected String type;
    protected String wantFood;

    // 생성자, 이름, 나이 매개변수로 받음, 상속끼리만 사용
    protected Animal (String name, int age, String type, String wantFood) {
        this.name = name;
        this.age = age;
        this.type = type;
        this.wantFood = wantFood;
    }

    // 울음소리 메서드
    public abstract void makeSound();

    // 동물 상태 확인을 위한 게터
    public int getHappiness() {
        return this.happiness;
    }

    public int getHunger() {
        return this.hunger;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public String getType() {
        return this.type;
    }

    public String getWantFood() {
        return this.wantFood;
    }

    // 행복도 증가 세터
    public void setHappiness(int increase) {
        this.happiness += increase;
    }

    // 배고픔 감소 세터
    public void setHunger(int decrease) {
        this.hunger -= decrease;
    }
}
