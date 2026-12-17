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

        ReservationService ac21 = newService(2, 2);
        String accepted = ac21.reserve("S01", "R01", 2);
        passed += check("AC-2.1",
                accepted + " | " + ac21.reservedQuantity("S01", "R01")
                        + " | " + ac21.query("R01"),
                "預訂成功：雞腿飯 2 份 | 2 | 雞腿飯，已售完");

        ReservationService ac22 = newService(3, 2);
        String setup = ac22.reserve("S01", "R02");
        String limitReached = ac22.reserve("S01", "R02", 1);
        passed += check("AC-2.2",
                setup + " | " + limitReached + " | " + ac22.reservedQuantity("S01", "R02")
                        + " | " + ac22.query("R02"),
                "預訂成功：限量咖哩飯 1 份 | 此餐盒每人限訂 1 份 | 1 | 限量咖哩飯，剩餘 1 份");

        ReservationService ac23 = newService(1, 2);
        String notEnough = ac23.reserve("S02", "R01", 2);
        passed += check("AC-2.3",
                notEnough + " | " + ac23.reservedQuantity("S02", "R01")
                        + " | " + ac23.query("R01"),
                "剩餘份數不足 | 0 | 雞腿飯，剩餘 1 份");

        System.out.println("通過 " + passed + " / 6 條");
        if (passed != 6) {
            System.exit(1);
        }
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