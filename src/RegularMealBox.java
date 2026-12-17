public class RegularMealBox extends MealBox {
    public RegularMealBox(String id, String name, int remaining) {
        super(id, name, remaining);
    }

    @Override
    public int getLimitPerStudent() {
        return 2;
    }
}