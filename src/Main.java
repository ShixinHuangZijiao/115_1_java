import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<MealBox> mealBoxes = new ArrayList<MealBox>();
        mealBoxes.add(new RegularMealBox("R01", "雞腿飯", 3));
        mealBoxes.add(new LimitedMealBox("R02", "限量咖哩飯", 2));

        ReservationService service = new ReservationService(mealBoxes);

        Scanner scanner = new Scanner(System.in);
        System.out.print("請輸入餐盒編號：");
        String mealId = scanner.nextLine().trim();
        System.out.println(service.query(mealId));
        scanner.close();
    }
}

