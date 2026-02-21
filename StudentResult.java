// Student Result System - Java Version

class Student {
    String name;
    int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    double calculateAverage() {
        return (double) calculateTotal() / marks.length;
    }

    String calculateGrade() {
        double avg = calculateAverage();
        if (avg >= 90)
            return "A";
        else if (avg >= 75)
            return "B";
        else if (avg >= 50)
            return "C";
        else
            return "Fail";
    }
}

public class StudentResult {
    public static void main(String[] args) {
        int[] marks = {85, 90, 88, 92, 79};
        Student student1 = new Student("Vignesh", marks);

        System.out.println("Student Name: " + student1.name);
        System.out.println("Total Marks: " + student1.calculateTotal());
        System.out.println("Average: " + student1.calculateAverage());
        System.out.println("Grade: " + student1.calculateGrade());
    }
}
