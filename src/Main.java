public class Main {

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {

        Student s1 = new Student("Ayagul Zhumadil", "001", "Big Data Analysis");
        Student s2 = new Student("Kairat Nurtas", "002", "Cyber Security");
        Student s3 = new Student("Tolegali Toreali", "003", "Media Technology");
        Student s4 = new Student("Erke Esmahan", "004", "Electronic Engineering");
        Student s5 = new Student("Aikyn Tolepbergen", "005", "Software Engineering");

        s1.updateGPA(3.5);
        s1.addCredits(60);
        s2.updateGPA(3.7);
        s2.addCredits(36);
        s3.updateGPA(2.7);
        s3.addCredits(35);
        s4.updateGPA(3.9);
        s4.addCredits(40);
        s5.updateGPA(2.8);
        s5.addCredits(24);

        // Print details
        System.out.println("Students");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        // Course
        Course course = new Course("Object-Oriented Programming", "Aidynkyzy Aidana", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        System.out.println("\nCourse");
        System.out.println(course);
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());
        Student highest = course.highestCreditStudent();
        System.out.println("Highest-credit student: " + highest.getName() + " (" + highest.getCredits() + " credits)");

        // Part 2: array processing
        Student[] all = {s1, s2, s3, s4, s5};
        System.out.println("\nArray Processing");
        Student top = getTopStudent(all);
        System.out.println("Top GPA student: " + top.getName() + " (" + top.getGpa() + ")");
        System.out.println("Honors students: " + countHonors(all));
        System.out.println("Total credits: " + totalCredits(all));

        // Error handling demo
        System.out.println("\nError Handling");
        try {
            s1.updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            course.addStudent(s1, 10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}