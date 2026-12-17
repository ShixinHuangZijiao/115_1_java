import java.util.ArrayList;

public class AcceptanceCheck {
    private static int passed = 0;

    public static void main(String[] args) {
        ac11();
        ac12();
        ac13();
        ac21();
        ac22();
        ac23();
        ac31();
        ac32();
        ac33();

        System.out.println("通過 " + passed + " / 9 條");
        if (passed != 9) {
            System.exit(1);
        }
    }

    // AC-1.1：R01 剩 3 份，查詢 R01 → 「雞腿飯，剩餘 3 份」。
    private static void ac11() {
        ReservationService service = newService(3, 2); // 前提
        String result = service.query("R01");          // 操作
        check("AC-1.1", "查詢有庫存的餐盒", result,     // 預期
                "雞腿飯，剩餘 3 份");
    }

    // AC-1.2：R02 剩 0 份，查詢 R02 → 「限量咖哩飯，已售完」。
    private static void ac12() {
        ReservationService service = newService(3, 0);
        String result = service.query("R02");
        check("AC-1.2", "查詢已售完的餐盒", result,
                "限量咖哩飯，已售完");
    }

    // AC-1.3：系統沒有 R99，查詢 R99 → 「查無此餐盒」。
    private static void ac13() {
        ReservationService service = newService(3, 2);
        String result = service.query("R99");
        check("AC-1.3", "查詢不存在的餐盒", result,
                "查無此餐盒");
    }

    // AC-2.1：R01 剩 2 份、S01 未訂，S01 訂 R01 2 份 → 成功；S01 已訂 2 份，庫存剩 0 份。
    private static void ac21() {
        ReservationService service = newService(2, 2);
        String result = service.reserve("S01", "R01", 2);
        check("AC-2.1", "預訂成功並扣庫存",
                result + " | " + service.reservedQuantity("S01", "R01")
                        + " | " + service.query("R01"),
                "預訂成功：雞腿飯 2 份 | 2 | 雞腿飯，已售完");
    }

    // AC-2.2：R02 剩 1 份、S01 已訂 1 份，S01 再訂 R02 1 份 → 拒絕；份數與庫存不變。
    private static void ac22() {
        ReservationService service = newService(3, 2);
        String setup = service.reserve("S01", "R02"); // 前提：已訂 1 份，庫存剩 1 份
        String result = service.reserve("S01", "R02", 1);
        check("AC-2.2", "超過限量餐盒個人上限",
                setup + " | " + result + " | " + service.reservedQuantity("S01", "R02")
                        + " | " + service.query("R02"),
                "預訂成功：限量咖哩飯 1 份 | 此餐盒每人限訂 1 份 | 1 | 限量咖哩飯，剩餘 1 份");
    }

    // AC-2.3：R01 剩 1 份、S02 未訂，S02 訂 R01 2 份 → 拒絕；不新增預訂，庫存仍剩 1 份。
    private static void ac23() {
        ReservationService service = newService(1, 2);
        String result = service.reserve("S02", "R01", 2);
        check("AC-2.3", "庫存不足被拒絕",
                result + " | " + service.reservedQuantity("S02", "R01")
                        + " | " + service.query("R01"),
                "剩餘份數不足 | 0 | 雞腿飯，剩餘 1 份");
    }

    // AC-3.1：R01 剩 0 份、S01 已訂 2 份，S01 取消 R01 → 成功；紀錄移除，庫存變成 2 份。
    private static void ac31() {
        ReservationService service = newService(2, 2);
        String setup = service.reserve("S01", "R01", 2); // 前提：已訂 2 份，庫存剩 0 份
        String stockBefore = service.query("R01");
        String result = service.cancel("S01", "R01");
        check("AC-3.1", "取消成功並加回庫存",
                setup + " | " + stockBefore + " | " + result
                        + " | " + service.reservedQuantity("S01", "R01") + " | " + service.query("R01"),
                "預訂成功：雞腿飯 2 份 | 雞腿飯，已售完 | 取消成功：雞腿飯 2 份 | 0 | 雞腿飯，剩餘 2 份");
    }

    // AC-3.2：R01 剩 2 份、S01 未訂、S02 已訂 1 份，S01 取消 R01 → 拒絕；S02 紀錄與庫存不變。
    private static void ac32() {
        ReservationService service = newService(3, 2);
        String setup = service.reserve("S02", "R01", 1); // 前提：S02 已訂 1 份，庫存剩 2 份
        String result = service.cancel("S01", "R01");
        check("AC-3.2", "不能取消他人的預訂",
                setup + " | " + result + " | " + service.reservedQuantity("S02", "R01")
                        + " | " + service.reservedQuantity("S01", "R01") + " | " + service.query("R01"),
                "預訂成功：雞腿飯 1 份 | 查無你的預訂 | 1 | 0 | 雞腿飯，剩餘 2 份");
    }

    // AC-3.3：S01 已取消 R01、庫存剩 2 份，再取消一次 → 拒絕；庫存仍是 2 份。
    private static void ac33() {
        ReservationService service = newService(2, 2);
        String setup = service.reserve("S01", "R01", 2);
        String first = service.cancel("S01", "R01"); // 前提：已成功取消一次
        String result = service.cancel("S01", "R01");
        check("AC-3.3", "重複取消不會重複加回庫存",
                setup + " | " + first + " | " + result
                        + " | " + service.reservedQuantity("S01", "R01") + " | " + service.query("R01"),
                "預訂成功：雞腿飯 2 份 | 取消成功：雞腿飯 2 份 | 查無你的預訂 | 0 | 雞腿飯，剩餘 2 份");
    }

    private static ReservationService newService(int chickenStock, int curryStock) {
        ArrayList<MealBox> mealBoxes = new ArrayList<MealBox>();
        mealBoxes.add(new RegularMealBox("R01", "雞腿飯", chickenStock));
        mealBoxes.add(new LimitedMealBox("R02", "限量咖哩飯", curryStock));
        return new ReservationService(mealBoxes);
    }

    private static void check(String id, String description, String actual, String expected) {
        if (expected.equals(actual)) {
            System.out.println("PASS " + id + " " + description);
            passed++;
        } else {
            System.out.println("FAIL " + id + " " + description);
            System.out.println("  預期：" + expected);
            System.out.println("  實際：" + actual);
        }
    }
}
