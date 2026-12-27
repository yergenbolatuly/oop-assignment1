# Assignment 1: Course and University

- **Author:** Yergenbolatuly Yernur
- **Group:** IT-2608
- **Course:** Object-Oriented Programming
- **Variant:** 7, Main entity is Course and container is University

`src/Course.java` - is the main entity. There is: ID, title, credits, fee, capacity, enrolled and finished

`src/University.java` - there is array that stores courses, and it can add, remove, search and calculate statistics

`src/Main.java` - show how it works without input

`src/CourseTest.java` - checks code and prints PASS or FAIL

## How to run

Open terminal in the main folder. 
Then:

-   `javac -d out src/*.java` - compile code and create out folder with .class files. 
-   `java -cp out Main` - run Main.class
-   `java -cp out CourseTest` - run CourseTest.class