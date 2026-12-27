public class Course {
    private static final int MAX_CREDITS = 10;
    private static final int DEF_CAPACITY = 30;
    private static final double DEF_FEE = 50000;

    private String title;
    private int credits;
    private double fee;
    private int capacity;
    private int enrolled;
    private boolean finished;

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be empty");
        }
        this.title = title;
    }

    public void setCredits(int credits) {
        if (credits < 1 || credits > MAX_CREDITS) {
            throw new IllegalArgumentException("Credits must be from 1 to " + MAX_CREDITS);
        }
        this.credits = credits;
    }

    public void setFee(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Fee must not be negative");
        }
        this.fee = fee;
    }

    public void setCapacity(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        if (capacity < enrolled) {
            throw new IllegalArgumentException("Capacity must not be less than enrolled students");
        }
        this.capacity = capacity;
    }

}