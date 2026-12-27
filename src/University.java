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
}