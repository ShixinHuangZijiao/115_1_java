public class LimitedMealBox extends MealBox {
    public LimitedMealBox(String id, String name, int remaining) {
        super(id, name, remaining);
    }

    @Override
    public int getLimitPerStudent() {
        return 1;
    }
}