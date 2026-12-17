import java.util.ArrayList;

public class AcceptanceCheck {
    public static void main(String[] args) {
        int passed = 0;

        passed += check("AC-1.1", newService(3, 2).query("R01"),
                "雞腿飯，剩餘 3 份");

        passed += check("AC-1.2", newService(3, 0).query("R02"),
                "限量咖哩飯，已售完");

        passed += check("AC-1.3", newService(3, 2).query("R99"),
                "查無此餐盒");

        System.out.println("通過 " + passed + " / 3 條");
    }

    private static ReservationService newService(int chickenStock, int curryStock) {
        ArrayList<MealBox> mealBoxes = new ArrayList<MealBox>();
        mealBoxes.add(new RegularMealBox("R01", "雞腿飯", chickenStock));
        mealBoxes.add(new LimitedMealBox("R02", "限量咖哩飯", curryStock));
        return new ReservationService(mealBoxes);
    }

    private static int check(String id, String actual, String expected) {
        if (expected.equals(actual)) {
            System.out.println(id + " PASS");
            return 1;
        }
        System.out.println(id + " FAIL");
        System.out.println("  預期：" + expected);
        System.out.println("  實際：" + actual);
        return 0;
    }
}