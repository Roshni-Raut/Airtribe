package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Enrollment.STATUS;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);
    private final static StudentService ss = new StudentService();
    private final static CourseService cs = new CourseService();
    private final static EnrollmentService es = new EnrollmentService(ss, cs);

    public static void main(String[] args) {
        boolean isrunning = true;

        while (isrunning) {
            try {
                System.out.println("\n=========== Welcome to Student Course Management System ===========");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search Student");
                System.out.println("4. Deactivate Student");
                System.out.println("5. Reactivate Student");
                System.out.println("6. Update Student");

                System.out.println("\n--- Course Management ---");
                System.out.println("7. Add Course");
                System.out.println("8. View All Courses");
                System.out.println("9. Search Course");
                System.out.println("10. Deactivate Course");
                System.out.println("11. Activate Course");

                System.out.println("\n--- Enrollment Management ---");
                System.out.println("12. Enroll Student");
                System.out.println("13. View Student Enrollments");
                System.out.println("14. Update Enrollment Status");

                System.out.println("\n0. Exit");
                System.out.print("\nEnter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 0:
                        System.out.println("GoodBye !!!");
                        isrunning = false;
                        break;

                    case 1:
                        System.out.println("Enter Student details");
                        System.out.print("First Name: ");
                        String fname = scanner.nextLine();
                        if (fname.isBlank() || fname.isEmpty()) {
                            throw new InvalidInputException("Invalid First name of student");
                        }
                        System.out.print("Last Name: ");
                        String lname = scanner.nextLine();
                        if (lname.isBlank() || lname.isEmpty()) {
                            throw new InvalidInputException("Invalid Last name of student");
                        }
                        System.out.print("Batch: ");
                        String batch = scanner.nextLine();
                        if (batch.isBlank() || batch.isEmpty()) {
                            throw new InvalidInputException("Batch name should not be Empty or null !!!");
                        }
                        System.out.print("Email (Optional): ");
                        String email = scanner.nextLine();
                        ss.addStudent(fname, lname, batch, email);
                        System.out.println("Student added successfully!!!");
                        break;

                    case 2:
                        List<Student> students = ss.getAllStudents();
                        if (students.size() != 0) {
                            displayStudents(students);
                        }
                        break;

                    case 3:
                        System.out.print("Enter student id to search: ");
                        int studentId = scanner.nextInt();
                        Student student = ss.getStudentById(studentId);
                        displayStudents(new ArrayList<>(List.of(student)));
                        break;

                    case 4:
                        System.out.print("Enter Student id to deactivate: ");
                        studentId = scanner.nextInt();
                        ss.deactivateStudent(studentId);
                        break;

                    case 5:
                        System.out.print("Enter Student id to reactivate: ");
                        studentId = scanner.nextInt();
                        ss.reActivateStudent(studentId);
                        break;

                    case 6:
                        System.out.print("Enter Student id to update: ");
                        studentId = scanner.nextInt();
                        scanner.nextLine();
                        Student studentOld = ss.getStudentById(studentId);
                        System.out.println("Current details of student");
                        displayStudents(new ArrayList<>(List.of(studentOld)));
                        System.out.println("Now enter new details ");
                        System.out.print("First Name: ");
                        fname = scanner.nextLine();
                        if (fname.isBlank() || fname.isEmpty()) {
                            throw new InvalidInputException("Invalid First name of student");
                        }
                        System.out.print("Last Name: ");
                        lname = scanner.nextLine();
                        if (lname.isBlank() || lname.isEmpty()) {
                            throw new InvalidInputException("Invalid Last name of student");
                        }
                        System.out.print("Batch: ");
                        batch = scanner.nextLine();
                        if (batch.isBlank() || batch.isEmpty()) {
                            throw new InvalidInputException("Batch name should not be Empty or null !!!");
                        }
                        System.out.print("Email (Optional): ");
                        email = scanner.nextLine();
                        Student s = new Student(studentId, fname, lname, batch, email, studentOld.isActive());
                        ss.updateStudent(s);
                        break;
                    case 7:
                        System.out.println("Enter Details of Course");
                        System.out.print("Name: ");
                        String courseName = scanner.nextLine();
                        if (courseName.isBlank() || courseName.isEmpty()) {
                            throw new InvalidInputException("Course name should not be Empty or null !!!");
                        }
                        System.out.print("Description: ");
                        String description = scanner.nextLine();
                        System.out.print("durationInWeeks: ");
                        int durationInWeeks = scanner.nextInt();
                        cs.addCourse(courseName, description, durationInWeeks);
                        System.out.println("Couse added successfully !!!");
                        break;

                    case 8:
                        cs.displayAll();
                        break;

                    case 9:
                        System.out.print("Enter Course id to search: ");
                        int courseId = scanner.nextInt();
                        cs.display(courseId);
                        break;

                    case 10:
                        System.out.print("Enter Course id to deactivate: ");
                        courseId = scanner.nextInt();
                        cs.deactivateCourse(courseId);
                        break;

                    case 11:
                        System.out.print("Enter Course id to reactivate: ");
                        courseId = scanner.nextInt();
                        cs.activateCourse(courseId);
                        break;

                    case 12:
                        System.out.println("For Enrollment Enter below details ");
                        System.out.print("Student ID: ");
                        studentId = scanner.nextInt();
                        System.out.print("Course ID: ");
                        courseId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter enrollment date (yyyy-MM-dd): ");
                        LocalDate enrollmentDate = LocalDate.parse(scanner.nextLine());
                        es.enrollStudent(studentId, courseId, enrollmentDate);
                        break;

                    case 13:
                        System.out.println("For Student id to check enrollments");
                        System.out.print("Student ID: ");
                        studentId = scanner.nextInt();
                        List<Enrollment> enrollmentlist = es.getEnrollmentsByStudent(studentId);
                        if (enrollmentlist.size() != 0) {
                            for (Enrollment e : enrollmentlist) {
                                displayEnrollment(e);
                            }
                        }
                        break;

                    case 14:
                        System.out.print("Enter enrollment id to be updated: ");
                        int enrollmentId = scanner.nextInt();
                        Enrollment e = es.getEnrollmentById(enrollmentId);
                        System.out.println("Current Enrollment:");
                        displayEnrollment(e);
                        scanner.nextLine();
                        System.out.print("Enter status (ACTIVE | COMPLETED | CANCELLED): ");
                        String status = scanner.nextLine().trim();
                        if (status.equalsIgnoreCase("ACTIVE")) {
                            es.updateEnrollmentStatus(enrollmentId, STATUS.ACTIVE); 
                        }else if (status.equalsIgnoreCase("COMPLETED")) {
                            es.updateEnrollmentStatus(enrollmentId, STATUS.COMPLETED); 
                        }else if (status.equalsIgnoreCase("CANCELLED")) {
                            es.updateEnrollmentStatus(enrollmentId, STATUS.CANCELLED); 
                        }else {
                            throw new InvalidInputException("Invalid status !!!");
                        }
                        break;

                    default:
                        System.out.println("Invalid choice!!!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number!!!");
                scanner.nextLine(); // Consume invalid input
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Exception occurred: " + e.getMessage());
            }
        }
    }

    public static void displayStudents(List<Student> students) {
        if (students.size() == 0) {
            System.out.println("No Student found!!!");
            return;
        }
        for (Student s : students) {
            if (s.getEmail().isEmpty()) {
                System.out.println(
                        "ID: " + s.getId() + " | FirstName: " + s.getFirstName() + " | LastName: " + s.getLastName()
                        + " | Batch: " + s.getBatch() + " | Active: " + s.isActive()); 
            }else {
                System.out.println(
                        "ID: " + s.getId() + " | FirstName: " + s.getFirstName() + " | LastName: " + s.getLastName()
                        + " | Email: " + s.getEmail() + " | Batch: " + s.getBatch() + " | Active: " + s.isActive());
            }
        }
    }

    public static void displayEnrollment(Enrollment e) {
        System.out.println(
                "ID: " + e.getId() + " | Course ID: " + e.getCourseId() + " | Student ID: " + e.getStudentId()
                + " | Enrollment Date: " + e.getEnrollmentDate() + " | Status: " + e.getStatus());

    }
}
