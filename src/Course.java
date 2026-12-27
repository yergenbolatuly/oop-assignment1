public class Course {
    private static final int MAX_CREDITS = 10;
    private static final int DEF_CAPACITY = 30;
    private static final double DEF_FEE = 50000;

    private static int nextID = 1;
    private final int id;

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

    public Course(String title, int credits, double fee, int capacity) {
        setTitle(title);
        setCredits(credits);
        setFee(fee);
        setCapacity(capacity);
        this.enrolled = 0;
        this.finished = false;
        this.id = nextID++;
    }

    public Course(String title, int credits) {
        this(title, credits, DEF_FEE, DEF_CAPACITY);
    }

    public int getID() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }

    public double getFee() {
        return fee;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getEnrolled() {
        return enrolled;
    }

    public boolean isFinished() {
        return finished;
    }

    @Override
    public String toString() {
        return "#" + id + " " + title + " | credits: " + credits
                + " | fee: " + fee + " | students: " + enrolled + "/" + capacity
                + " | finished: " + finished;
    }

    public boolean isFull() {
        return enrolled == capacity;
    }

    public boolean enroll() {
        if (finished || isFull()) {
            return false;
        }
        enrolled++;
        return true;
    }

    public boolean drop() {
        if (enrolled == 0) {
            return false;
        }
        enrolled--;
        return true;
    }

    public boolean finish() {
        if (finished) {
            return false;
        }
        finished = true;
        return true;
    }

    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Discount must be from 0 to 100");
        }
        fee = fee - fee * percent / 100;
    }

}