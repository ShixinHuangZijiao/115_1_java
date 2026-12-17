public abstract class MealBox {
    private String id;
    private String name;
    private int remaining;

    protected MealBox(String id, String name, int remaining) {
        this.id = id;
        this.name = name;
        this.remaining = remaining;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getRemaining() {
        return remaining;
    }

    void deductStock(int quantity) {
        remaining -= quantity;
    }

    void restoreStock(int quantity) {
        remaining += quantity;
    }

    public abstract int getLimitPerStudent();
}