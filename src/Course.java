public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;

        if (size < 0) {
            throw new IllegalArgumentException("Invalid course size");
        }

        this.students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            System.out.println("Invalid student index");
            return;
        }

        if (s == null) {
            System.out.println("Invalid student");
            return;
        }

        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return sum / count;
    }

    public Student highestCreditStudent() {
        Student highest = null;

        for (Student s : students) {
            if (s != null) {
                if (highest == null ||
                        s.getCredits() > highest.getCredits()) {
                    highest = s;
                }
            }
        }

        return highest;
    }

    @Override
    public String toString() {
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }

        return "Course: " + courseName +
                ", Instructor: " + instructor +
                ", Students: " + count +
                ", Average GPA: " + String.format(java.util.Locale.US, "%.2f", courseAverageGPA());
    }
}