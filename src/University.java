public class University {
    private final String name;
    private final Course[] courses;
    private int count;

    public University(String name, int maxCourses) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("University name must not be empty");
        }
        if (maxCourses < 1) {
            throw new IllegalArgumentException("Max courses must be at least 1");
        }
        this.name = name;
        this.courses = new Course[maxCourses];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public boolean add(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course must not be null");
        }
        if (count == courses.length) {
            return false;
        }
        courses[count] = course;
        count++;
        return true;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("No courses");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(courses[i]);
        }
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getID() == id) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public Course findById(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getID() == id) {
                return courses[i];
            }
        }
        return null;
    }

    public Course findByTitle(String title) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getTitle().equalsIgnoreCase(title)) {
                return courses[i];
            }
        }
        return null;
    }

    public double averageFee() {
        if (count == 0) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += courses[i].getFee();
        }
        return sum / count;
    }

    public int totalEnrolled() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += courses[i].getEnrolled();
        }
        return total;
    }

    public Course[] getAvailableCourses() {
        int available = 0;
        for (int i = 0; i < count; i++) {
            if (!courses[i].isFull() && !courses[i].isFinished()) {
                available++;
            }
        }

        Course[] result = new Course[available];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (!courses[i].isFull() && !courses[i].isFinished()) {
                result[index] = courses[i];
                index++;
            }
        }
        return result;
    }

}