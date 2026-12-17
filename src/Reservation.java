public class Reservation {
    private String studentId;
    private String mealId;
    private int quantity;

    public Reservation(String studentId, String mealId, int quantity) {
        this.studentId = studentId;
        this.mealId = mealId;
        this.quantity = quantity;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getMealId() {
        return mealId;
    }

    public int getQuantity() {
        return quantity;
    }

    void addQuantity(int quantity) {
        this.quantity += quantity;
    }
}