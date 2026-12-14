public class Main {

    public static void main(String[] args) {

        Student[] students = new Student[5];

        students[0] = new Student("Anna Smith", "001", "Computer Science");
        students[1] = new Student("Alex Brown", "002", "Software Engineering");
        students[2] = new Student("John Wilson", "003", "Cybersecurity");
        students[3] = new Student("Emma Davis", "004", "Computer Science");
        students[4] = new Student("David Miller", "005", "Software Engineering");

        students[0].updateGPA(3.8);
        students[1].updateGPA(3.2);
        students[2].updateGPA(3.9);
        students[3].updateGPA(3.6);
        students[4].updateGPA(2.9);

        students[0].addCredits(30);
        students[1].addCredits(25);
        students[2].addCredits(35);
        students[3].addCredits(40);
        students[4].addCredits(20);

        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");

        for (Student s : students) {
            System.out.println(s.toString());
        }

        Course course = new Course(
                "Object-Oriented Programming",
                "Instructor", 5
        );

        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n===== COURSE INFORMATION =====");
        System.out.println(course.toString());

        System.out.printf(java.util.Locale.US, "Average GPA: %.2f%n",
                course.courseAverageGPA());

        System.out.println("Highest credit student: "
                + course.highestCreditStudent());

        System.out.println("\n===== ARRAY PROCESSING =====");

        System.out.println("Top student: "
                + getTopStudent(students));

        System.out.println("Honors students: "
                + countHonors(students));

        System.out.println("Total credits: "
                + totalCredits(students));

        System.out.println("\n===== ERROR HANDLING TEST =====");

        Student test = new Student("Test Student", "006", "IT");

        test.updateGPA(5.0);
        test.addCredits(-10);
        course.addStudent(test, 10);

        System.out.println("Test student GPA: " + test.getGpa());
        System.out.println("Test student credits: " + test.getCredits());
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;

        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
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
}
