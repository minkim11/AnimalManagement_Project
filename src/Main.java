import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Zoo zoo = new Zoo();
        int selectMenu;

        while (true) {
            System.out.println("=== 동물원 관리 시스템 ===");
            System.out.println("1. 동물 등록\n2. 동물 목록 보기\n3. 동물과 놀기\n4. 먹이주기" +
                    "\n5. 동물 상태 확인\n6. 울음소리 듣기\n7. 특별 능력 사용\n8. 종료");
            System.out.print("메뉴를 선택하세요: ");
            // 숫자 이외의 값 입력시 예외 처리
            try {
                selectMenu = scanner.nextInt();
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("숫자를 입력해주세요!");
                continue;
            }
            // 입력한 숫자에 따른 기능 사용
            switch (selectMenu) {
                case 1:
                    menu1(scanner, zoo);
                    break;
                case 2:
                    // 동물 목록 불러오기
                    System.out.println("====== 동물 목록 ======");
                    zoo.animalListCheck();
                    break;
                case 3:
                    menu3(scanner, zoo);
                    break;
                case 4:
                    menu4(scanner, zoo);
                    break;
                case 5:
                    menu5(scanner, zoo);
                    break;
                case 6:
                    menu6(scanner, zoo);
                    break;
                case 7:
                    menu7(scanner, zoo);
                    break;
                case 8:
                    System.out.println("종료합니다.");
                    scanner.close();
                    return;
            }
        }
    }

    // case에 따른 기능
    // 1. 동물 등록 (매개변수 입력값 받기)
    public static void menu1(Scanner scanner, Zoo zoo) {
        int age = 0;
        int typeNum = 0;
        System.out.print("동물 이름을 입력하세요: ");
        String name = scanner.next();
        // 잘못된 입력값 예외처리
        try {
            System.out.print("동물 나이를 입력하세요: ");
            age = scanner.nextInt();
            System.out.print("동물 종류를 선택하세요 (1.강아지 2.고양이 3.독수리 4.펭귄 5.사자 6.코끼리 7.뱀 8.거북이): ");
            typeNum = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("동물 등록에 실패하였습니다.");
            System.out.println("나이 또는 종류에 숫자를 입력해주세요!");
            scanner.nextLine();
            return;
        }
        zoo.registration(name, age, typeNum);
    }

    // 3. 동물과 놀기 (동물 선택)
    public static void menu3(Scanner scanner, Zoo zoo) {
        System.out.println("놀아줄 동물을 선택하세요.");
        // 동물 목록 보여줌
        zoo.animalListCheck();
        System.out.print("선택: ");
        // 동물 번호 반환 메서드 매게변수 사용
        zoo.play(animalNum(scanner));
    }

    // 4. 먹이주기 (동물 선택)
    public static void  menu4(Scanner scanner, Zoo zoo) {
        System.out.println("먹이를 줄 동물을 선택하세요: ");
        zoo.animalListCheck();
        System.out.print("선택: ");
        int num = animalNum(scanner);
        System.out.println("먹이를 선택하세요. chicken, pork, fish, vegetable: ");
        String foodName = scanner.next();
        zoo.feed(num, foodName.toUpperCase());
    }

    // 5. 동물 상태 확인 (동물 선택)
    public static void menu5(Scanner scanner, Zoo zoo) {
        System.out.println("상태를 확인할 동물을 선택하세요: ");
        zoo.animalListCheck();
        System.out.print("선택: ");
        zoo.status(animalNum(scanner));
    }

    // 6. 동물 울음소리 듣기 (동물 선택)
    public static void menu6(Scanner scanner, Zoo zoo) {
        System.out.println("울음소리를 들을 동물을 선택하세요: ");
        zoo.animalListCheck();
        System.out.print("선택: ");
        zoo.animalSound(animalNum(scanner));
    }

    // 7. 동물 특수 능력 (동물 선택)
    public  static void  menu7(Scanner scanner, Zoo zoo) {
        System.out.println("특별 능력을 사용할 동물을 선택하세요: ");
        zoo.animalListCheck();
        System.out.print("선택: ");
        zoo.animalAction(animalNum(scanner));
    }

    // 동물 번호 반환 메서드 (숫자 이외의 값 입력시 예외 처리)
    public static int animalNum(Scanner scanner) {
        int num = 0;
        // 동물 번호 1부터 시작이기 때문에 올바른 값 입력시 반환
        while (num <= 0) {
            try {
                num = scanner.nextInt();
            } catch (InputMismatchException e) {
                num = 0;
                System.out.println("숫자를 입력해주세요!");
                scanner.nextLine();
            }
        } return num;
    }
}
