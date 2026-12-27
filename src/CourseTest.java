public class CourseTest {
    public static void main(String[] args) {
        testNormal();
        testBoundary();
        testInvalid();
    }

    static void testNormal() {
        System.out.println("--- Normal ---");
        Course java = new Course("Java", 5, 60000, 25);
        Course databases = new Course("Databases", 4, 40000, 20);
        check("title is saved", java.getTitle().equals("Java"));
        check("next course gets the next ID", databases.getID() == java.getID() + 1);

        java.enroll();
        check("enroll adds one student", java.getEnrolled() == 1);
        databases.applyDiscount(50);
        check("50% discount halves the fee", databases.getFee() == 20000);

        University university = new University("AITU", 5);
        university.add(java);
        university.add(databases);
        check("average fee is correct", university.averageFee() == 40000);
        check("course is found by ID", university.findById(java.getID()) == java);
        check("remove by ID works", university.removeById(java.getID())
                && university.getCount() == 1
                && university.findById(java.getID()) == null);

        databases.finish();
        check("finish marks the course as finished", databases.isFinished());
    }

    static void testBoundary() {
        System.out.println("--- Boundary ---");
        check("1 credit is accepted", new Course("Min", 1).getCredits() == 1);
        check("10 credits are accepted", new Course("Max", 10).getCredits() == 10);
        check("fee 0 is accepted", new Course("Free", 5, 0, 10).getFee() == 0);

        Course small = new Course("Small", 5, 1000, 1);
        check("drop from an empty course returns false", !small.drop());
        small.enroll();
        check("enroll to a full course returns false", !small.enroll());

        Course old = new Course("Old", 5);
        old.finish();
        check("enroll to a finished course returns false", !old.enroll());
        check("second finish returns false", !old.finish());

        University university = new University("AITU", 1);
        check("average fee of an empty university is 0", university.averageFee() == 0);
        check("remove from an empty university returns false", !university.removeById(1));
        university.add(small);
        check("add to a full university returns false", !university.add(new Course("Extra", 5)));
        check("full course is not in the available list", university.getAvailableCourses().length == 0);
    }

    static void testInvalid() {
        System.out.println("--- Invalid ---");
        try {
            new Course("", 5);
            check("empty title is rejected", false);
        } catch (IllegalArgumentException e) {
            check("empty title is rejected", true);
        }

        try {
            new Course("Java", 11);
            check("11 credits are rejected", false);
        } catch (IllegalArgumentException e) {
            check("11 credits are rejected", true);
        }

        Course course = new Course("Java", 5);
        try {
            course.setFee(-1);
            check("negative fee is rejected", false);
        } catch (IllegalArgumentException e) {
            check("negative fee is rejected and not saved", course.getFee() == 50000);
        }

        try {
            new University("AITU", 5).add(null);
            check("null course is rejected", false);
        } catch (IllegalArgumentException e) {
            check("null course is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
