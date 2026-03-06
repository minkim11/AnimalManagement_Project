import animals.*;

import java.util.ArrayList;

//동물 관리 클래스
public class Zoo {

    // 동물 목록
    public ArrayList<Animal> animalList = new ArrayList<>();

    // 타입에 따른 동물 목록에 등록 메서드 (1. 강아지 2. 고양이)
    public void registration(String name, int age, int typeNum) {
        switch (typeNum) {
            case 1:
                Dog dog = new Dog(name, age);
                System.out.printf("%s(강아지, %d살)가 등록되었습니다.%n", name, age);
                animalList.add(dog);
                break;
            case 2:
                Cat cat = new Cat(name, age);
                System.out.printf("%s(고양이, %d살)가 등록되었습니다.%n", name, age);
                animalList.add(cat);
                break;
            case 3:
                Eagle eagle = new Eagle(name, age);
                System.out.printf("%s(독수리, %d살)가 등록되었습니다.%n", name, age);
                animalList.add(eagle);
                break;
            case 4:
                Penguin penguin = new Penguin(name, age);
                System.out.printf("%s(펭귄, %d살)가 등록되었습니다.%n", name, age);
                animalList.add(penguin);
                break;
            case 5:
                Lion lion = new Lion(name, age);
                System.out.printf("%s(사자, %d살)가 등록되었습니다.%n", name, age);
                animalList.add(lion);
                break;
            case 6:
                Elephant elephant = new Elephant(name, age);
                System.out.printf("%s(코끼리, %d살)가 등록되었습니다.%n", name, age);
                animalList.add(elephant);
                break;
            case 7:
                Snake snake = new Snake(name, age);
                System.out.printf("%s(뱀, %d살)가 등록되었습니다.%n", name, age);
                animalList.add(snake);
                break;
            case 8:
                Turtle turtle = new Turtle(name, age);
                System.out.printf("%s(거북이, %d살)가 등록되었습니다.%n", name, age);
                animalList.add(turtle);
                break;
        }
    }

    // 동물 목록 보기 메서드
    public void animalListCheck() {
        int i = 1;
        for (Animal animal : animalList) {
            System.out.println(i++ + ". " + animal.getName() + "(" + animal.getType() +")");
        }
        if (animalList.isEmpty()) {
            System.out.println("없음");
        }
    }

    // 동물과 놀아주기 메서드
    public void play(int animalNum) {
        // 예외처리 : 동물 목록 범위를 넘어가는 번호 입력시 메서드 종료
        if (animalNum > animalList.size() || animalNum < animalList.size()) {
            System.out.println("잘못된 번호입니다!");
            return;
        }
        // 동물 목록에서 사용자가 선택한 동물 객체화 (목록은 1부터 있기 때문에 인덱스 맞추기 위해 -1 해줌)
        Animal animal = animalList.get(animalNum - 1);
        String name = animal.getName();
        // 놀아주면 행복도 10 증가
        animal.setHappiness(10);
        int animalHappiness = animal.getHappiness();
        System.out.println(name+"가 행복해 합니다. (행복도 + 10) 현재 행복도: "+ animalHappiness);
    }

    // 동물 먹이주기 메서드
    public void feed(int animalNum, String foodName) {
        if (animalNum > animalList.size() || animalNum < animalList.size()) {
            System.out.println("잘못된 번호입니다!");
            return;
        }
        Animal animal = animalList.get(animalNum - 1);
        String name = animal.getName();
        Food[] food = Food.values();
        // 동물이 원하는 먹이 체크 기능, 적절하면 배고픔 수치 10 감소
        if (animal.getWantFood().equals(Food.valueOf(foodName).getCategory())) {
            animal.setHunger(10);
            int hunger = animal.getHunger();
            System.out.println(name+"가 만족해 합니다. (배고픔 - 10) 현재 배고픔: "+ hunger);
        } else {
            // 부적절한 먹이 제공시 경고 메시지
            System.out.println("먹이를 거부합니다.");
        }

    }

    // 동물 상태 확인, 게터로 가져와서 출력
    public void status(int animalNum) {
        if (animalNum > animalList.size() || animalNum < animalList.size()) {
            System.out.println("잘못된 번호입니다!");
            return;
        }
        Animal animal = animalList.get(animalNum - 1);
        String name = animal.getName();
        int happiness = animal.getHappiness();
        int hunger = animal.getHunger();
        System.out.println(name + "의 상태 - 행복도: " + happiness + " 배고픔:" + hunger);
    }

    // 동물 울음소리 듣기
    public void animalSound(int animalNum) {
        if (animalNum > animalList.size() || animalNum < animalList.size()) {
            System.out.println("잘못된 번호입니다!");
            return;
        }
        Animal animal = animalList.get(animalNum - 1);
        animal.makeSound();
    }

    // 동물 특수 능력
    public void animalAction (int animalNum) {
        if (animalNum > animalList.size() || animalNum < animalList.size()) {
            System.out.println("잘못된 번호입니다!");
            return;
        }
        Animal animal = animalList.get(animalNum - 1);

        if (animal instanceof Flyable) {
            ((Flyable) animal).fly();
        } else if (animal instanceof Swimmable) {
            ((Swimmable) animal).swim();
        } else {
            ((RunAway) animal).runAway();
            animalList.remove(animal);
        }
    }
}