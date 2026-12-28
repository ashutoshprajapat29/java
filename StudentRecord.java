public class StudentRecord {

    public static void main(String[] args) {

        // Primitive types store simple values; reference types refer to objects.
        // Local variables and references are typically held in the stack frame,
        // while objects are allocated on the heap.

        // Primitive data types
        int rollNo = 101;
        double percentage = 85.75;
        boolean isPassed = true;
        char grade = 'A';

        // Reference types
        String name = "Rahul Sharma";
        Student student = new Student();       // Object reference
        Student anotherStudent = null;         // Null reference

        // Display student details
        System.out.println("----- Student Record -----");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Percentage: " + percentage);
        System.out.println("Passed: " + isPassed);
        System.out.println("Grade: " + grade);
        System.out.println("Student Object: " + student);
        System.out.println("Student Details: " + student.getStudentDetails());
        System.out.println("Null Reference: " + anotherStudent);

        // Widening conversion: int to double (automatic)
        int number = 100;
        double widenedNumber = number;
        System.out.println("\nWidening (int to double): " + widenedNumber);

        // Narrowing conversion: double to int (explicit cast; decimal is truncated)
        double price = 99.99;
        int narrowedPrice = (int) price;
        System.out.println("Narrowing (double to int): " + narrowedPrice);

        // Wrapper class: autoboxing converts int to Integer
        int marks = 90;
        Integer wrappedMarks = marks;
        System.out.println("\nAutoboxing (int to Integer): " + wrappedMarks);

        // Unboxing converts Integer back to int
        int originalMarks = wrappedMarks;
        System.out.println("Unboxing (Integer to int): " + originalMarks);
    }
}

class Student {
    int id = 1;
    String course = "B.Tech";

    // Returns a formatted string containing the student's ID and course.
    String getStudentDetails() {
        return "ID: " + id + ", Course: " + course;
    }
}
