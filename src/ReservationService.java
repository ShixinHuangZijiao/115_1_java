import java.util.ArrayList;

public class ReservationService {
    private ArrayList<MealBox> mealBoxes;
    private ArrayList<Reservation> reservations = new ArrayList<Reservation>();

    public ReservationService(ArrayList<MealBox> mealBoxes) {
        this.mealBoxes = mealBoxes;
    }

    public String query(String mealId) {
        MealBox mealBox = findMealBox(mealId);

        if (mealBox == null) {
            return "查無此餐盒";
        }
        if (mealBox.getRemaining() == 0) {
            return mealBox.getName() + "，已售完";
        }
        return mealBox.getName() + "，剩餘 " + mealBox.getRemaining() + " 份";
    }

    public String reserve(String studentId, String mealId) {
        return reserve(studentId, mealId, 1);
    }

    public String reserve(String studentId, String mealId, int quantity) {
        MealBox mealBox = findMealBox(mealId);
        if (mealBox == null) {
            return "查無此餐盒";
        }
        if (quantity <= 0) {
            return "請輸入正整數份數";
        }

        Reservation existing = findReservation(studentId, mealId);
        int alreadyReserved = existing == null ? 0 : existing.getQuantity();
        int limit = mealBox.getLimitPerStudent();
        if (quantity > limit - alreadyReserved) {
            return "此餐盒每人限訂 " + limit + " 份";
        }
        if (quantity > mealBox.getRemaining()) {
            return "剩餘份數不足";
        }

        if (existing == null) {
            reservations.add(new Reservation(studentId, mealId, quantity));
        } else {
            existing.addQuantity(quantity);
        }
        mealBox.deductStock(quantity);
        return "預訂成功：" + mealBox.getName() + " " + quantity + " 份";
    }

    public String cancel(String studentId, String mealId) {
        MealBox mealBox = findMealBox(mealId);
        if (mealBox == null) {
            return "查無此餐盒";
        }

        Reservation reservation = findReservation(studentId, mealId);
        if (reservation == null) {
            return "查無你的預訂";
        }

        int quantity = reservation.getQuantity();
        reservations.remove(reservation);
        mealBox.restoreStock(quantity);
        return "取消成功：" + mealBox.getName() + " " + quantity + " 份";
    }

    int reservedQuantity(String studentId, String mealId) {
        Reservation reservation = findReservation(studentId, mealId);
        return reservation == null ? 0 : reservation.getQuantity();
    }

    private Reservation findReservation(String studentId, String mealId) {
        for (Reservation reservation : reservations) {
            if (reservation.getStudentId().equals(studentId)
                    && reservation.getMealId().equals(mealId)) {
                return reservation;
            }
        }
        return null;
    }

    private MealBox findMealBox(String mealId) {
        for (MealBox mealBox : mealBoxes) {
            if (mealBox.getId().equals(mealId)) {
                return mealBox;
            }
        }
        return null;
    }
}