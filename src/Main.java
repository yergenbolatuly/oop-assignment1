public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Create courses ===");
        Course java = new Course("Java Programming", 5, 60000, 2);
        Course databases = new Course("Databases", 4, 40000, 25);
        Course physics = new Course("Physics", 3);   // default fee and capacity
        System.out.println(java);
        System.out.println(databases);
        System.out.println(physics);

        System.out.println("\n=== 2. Getters ===");
        System.out.println("ID: " + java.getID());
        System.out.println("Title: " + java.getTitle());
        System.out.println("Credits: " + java.getCredits());
        System.out.println("Fee: " + java.getFee());
        System.out.println("Capacity: " + java.getCapacity());
        System.out.println("Enrolled: " + java.getEnrolled());

        System.out.println("\n=== 3. Setters ===");
        physics.setTitle("Physics 1");
        physics.setCredits(4);
        physics.setFee(45000);
        physics.setCapacity(20);
        System.out.println("After changes: " + physics);

        System.out.println("\n=== 4. Course behaviour ===");
        System.out.println("Enroll 1st student: " + java.enroll());
        System.out.println("Enroll 2nd student: " + java.enroll());
        System.out.println("Enroll 3rd student (no seats): " + java.enroll());
        System.out.println("Is full: " + java.isFull());
        System.out.println("Drop from Databases (nobody there): " + databases.drop());
        databases.enroll();
        databases.enroll();
        System.out.println("Drop from Databases: " + databases.drop());
        databases.applyDiscount(10);
        System.out.println("Databases after 10% discount: " + databases);
        System.out.println("Finish Physics: " + physics.finish());
        System.out.println("Finish Physics again: " + physics.finish());
        System.out.println("Is finished: " + physics.isFinished());
        System.out.println("Enroll to Physics (finished): " + physics.enroll());

        System.out.println("\n=== 5. University: empty and full ===");
        University university = new University("Astana IT University", 3);
        System.out.println("Name: " + university.getName());
        System.out.println("Courses when empty:");
        university.printAll();
        System.out.println("Average fee when empty: " + university.averageFee());
        System.out.println("Add Java: " + university.add(java));
        System.out.println("Add Databases: " + university.add(databases));
        System.out.println("Add Physics: " + university.add(physics));
        System.out.println("Add History (array is full): " + university.add(new Course("History", 2)));
        System.out.println("Count: " + university.getCount());
        university.printAll();

        System.out.println("\n=== 6. Search ===");
        System.out.println("Find by ID 2: " + university.findById(2));
        System.out.println("Find by ID 99: " + university.findById(99));
        System.out.println("Find by title: " + university.findByTitle("physics 1"));

        System.out.println("\n=== 7. Statistics and filter ===");
        System.out.println("Average fee: " + university.averageFee());
        System.out.println("Total enrolled: " + university.totalEnrolled());
        System.out.println("Available courses:");
        for (Course course : university.getAvailableCourses()) {
            System.out.println(course);
        }

        System.out.println("\n=== 8. Remove by ID ===");
        System.out.println("Remove ID 2: " + university.removeById(2));
        System.out.println("Remove ID 2 again: " + university.removeById(2));
        university.printAll();

        System.out.println("\n=== 9. Validation ===");
        try {
            new Course("Broken course", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            java.setCapacity(1);   // 2 students are already enrolled
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            java.applyDiscount(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("The program did not stop");
    }
}
