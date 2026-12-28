
package practice_2;

class Person {
    private String name;
    private int age;

    // Parameterized constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Display person details
    public void displayPersonDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

class Student extends Person {
    private int rollNumber;
    private String branch;
    private double marks;

    // Parameterized constructor
    Student(String name, int age, int rollNumber, String branch, double marks) {

        super(name, age);

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100"
            );
        }

        this.rollNumber = rollNumber;
        this.branch = branch;
        this.marks = marks;
    }

    // Calculate grade
    public String calculateGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 80) return "B";
        else if (marks >= 70) return "C";
        else if (marks >= 60) return "D";
        else return "F";
    }

    // Display student details
    public void displayStudentDetails() {
        super.displayPersonDetails();

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());

        System.out.println("--------------------");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Karthik", 21, 42, "CMPN", 95);
        Student s2 = new Student("Arsh", 22, 66, "CMPN", 84);

        s1.displayStudentDetails();
        s2.displayStudentDetails();
    }
}
