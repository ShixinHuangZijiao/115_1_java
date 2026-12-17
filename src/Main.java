import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<MealBox> mealBoxes = new ArrayList<MealBox>();
        mealBoxes.add(new RegularMealBox("R01", "雞腿飯", 3));
        mealBoxes.add(new LimitedMealBox("R02", "限量咖哩飯", 2));

        ReservationService service = new ReservationService(mealBoxes);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("1. 查詢餐盒  2. 預訂餐盒  3. 取消預訂  0. 離開");
            System.out.print("請選擇功能：");
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();

            if ("1".equals(choice)) {
                System.out.print("請輸入餐盒編號：");
                if (!scanner.hasNextLine()) {
                    break;
                }
                System.out.println(service.query(scanner.nextLine().trim()));
            } else if ("2".equals(choice)) {
                System.out.print("請輸入學生編號：");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String studentId = scanner.nextLine().trim();
                if (!"S01".equals(studentId) && !"S02".equals(studentId)) {
                    System.out.println("查無此學生");
                    continue;
                }
                System.out.print("請輸入餐盒編號：");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String mealId = scanner.nextLine().trim();
                System.out.print("請輸入預訂份數：");
                if (!scanner.hasNextLine()) {
                    break;
                }
                Scanner quantityInput = new Scanner(scanner.nextLine().trim());
                if (!quantityInput.hasNextInt()) {
                    System.out.println("請輸入正整數份數");
                } else {
                    int quantity = quantityInput.nextInt();
                    if (quantityInput.hasNext() || quantity <= 0) {
                        System.out.println("請輸入正整數份數");
                    } else {
                        System.out.println(service.reserve(studentId, mealId, quantity));
                    }
                }
                quantityInput.close();
            } else if ("3".equals(choice)) {
                System.out.print("請輸入學生編號：");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String studentId = scanner.nextLine().trim();
                if (!"S01".equals(studentId) && !"S02".equals(studentId)) {
                    System.out.println("查無此學生");
                    continue;
                }
                System.out.print("請輸入餐盒編號：");
                if (!scanner.hasNextLine()) {
                    break;
                }
                System.out.println(service.cancel(studentId, scanner.nextLine().trim()));
            } else if ("0".equals(choice)) {
                running = false;
            } else {
                System.out.println("查無此功能");
            }
        }
        scanner.close();
    }
}

