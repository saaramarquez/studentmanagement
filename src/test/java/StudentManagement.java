public class StudentManagement {

    public static String getStudentResult(int marks) {
        if (marks >= 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public static void main(String[] args) {
        System.out.println("STUDENT MANAGEMENT SYSTEM");
        System.out.println("Student Name: Arun");
        System.out.println("Register Number: 101");
        System.out.println("Marks: 75");
        System.out.println("Result: " + getStudentResult(75));
    }
}