import java.util.ArrayList;

public class ReservationService {
    private ArrayList<MealBox> mealBoxes;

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

    private MealBox findMealBox(String mealId) {
        for (MealBox mealBox : mealBoxes) {
            if (mealBox.getId().equals(mealId)) {
                return mealBox;
            }
        }
        return null;
    }
}